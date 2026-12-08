#!/bin/sh
# Compiles the acceptance tests and runs them.
# Usage: sh run-acceptance.sh        (stub bridge)
#        sh run-acceptance.sh real   (bridge to the real system)
BRIDGE=${1:-stub}
mkdir -p out
javac -encoding UTF-8 -cp "lib/*" -d out src/test/java/projects/acceptance/*.java || exit 1
java -Dbridge="$BRIDGE" -cp "out:lib/*" projects.acceptance.AcceptanceRunner
