#!/usr/bin/env bash

set -euo pipefail

PROJECT_ROOT="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
OUTPUT_DIRECTORY="$PROJECT_ROOT/out"
RESOURCE_DIRECTORY="$PROJECT_ROOT/src/main/resources"

if [[ "$#" -gt 1 || ( "$#" -eq 1 && "$1" != "--compile-only" ) ]]; then
    echo "Usage: ./run.sh [--compile-only]" >&2
    exit 2
fi

if [[ -z "${PATH_TO_FX:-}" ]]; then
    echo "JavaFX SDK not configured." >&2
    echo "Set PATH_TO_FX to the JavaFX SDK's lib directory, then run ./run.sh again." >&2
    exit 1
fi

if [[ ! -d "$PATH_TO_FX" ]]; then
    echo "JavaFX SDK directory not found: $PATH_TO_FX" >&2
    exit 1
fi

JAVA_FX_DIRECTORY="$(cd -- "$PATH_TO_FX" && pwd)"
for module_jar in javafx.controls.jar javafx.fxml.jar; do
    if [[ ! -f "$JAVA_FX_DIRECTORY/$module_jar" ]]; then
        echo "JavaFX SDK is missing $module_jar in $JAVA_FX_DIRECTORY" >&2
        exit 1
    fi
done

mapfile -t JAVA_SOURCE_FILES < <(
    find "$PROJECT_ROOT/src/main/java" -type f -name '*.java' -print | sort
)

if [[ "${#JAVA_SOURCE_FILES[@]}" -eq 0 ]]; then
    echo "No Java source files found in src/main/java." >&2
    exit 1
fi

mkdir -p "$OUTPUT_DIRECTORY"
find "$OUTPUT_DIRECTORY" -type f -name '*.class' -delete

echo "Compiling Java source files..."
if ! javac --release 21 \
    --module-path "$JAVA_FX_DIRECTORY" \
    --add-modules javafx.controls,javafx.fxml \
    -d "$OUTPUT_DIRECTORY" \
    "${JAVA_SOURCE_FILES[@]}"; then
    echo "Compilation failed. Review the javac errors above and try again." >&2
    exit 1
fi

if [[ -d "$RESOURCE_DIRECTORY" ]]; then
    cp -R "$RESOURCE_DIRECTORY/." "$OUTPUT_DIRECTORY/"
fi

if [[ "$#" -eq 1 ]]; then
    echo "Compilation complete. Class files are in out/."
    exit 0
fi

echo "Compilation complete. Starting the application..."
exec java \
    --module-path "$JAVA_FX_DIRECTORY" \
    --add-modules javafx.controls,javafx.fxml \
    -cp "$OUTPUT_DIRECTORY" \
    com.propertytax.Main
