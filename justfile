project_root := justfile_directory()

_default:
    @just --list

# run backend
run-api:
    cd {{ project_root }}/ec-api && ./gradlew bootRun

# run frontend
run-ui:
    pnpm --dir {{ project_root}}/ec-ui run start

# format code
fmt:
    ktlint --format \
           --editorconfig={{ project_root }}/ec-api/.editorconfig \
           {{ project_root }}/ec-api/src/**/*.kt
    pnpm --dir {{ project_root}}/ec-ui run fmt

# docker up
[arg('profile', pattern='^(dev|test)$')]
dup profile='dev':
    #!/usr/bin/env bash
    set -euo pipefail

    docker compose -f {{ project_root }}/docker/compose.yml --profile {{ profile }} up -d

    if [[ "{{ profile }}" == "test" ]]; then
      until docker exec test_pg pg_isready -U $DATABASE_TEST_USER -d $DATABASE_TEST_NAME; do
        sleep 1
      done
      dbmate --url $DATABASE_TEST_URL up
    fi

# docker down
[arg('profile', pattern='^(dev|test)$')]
dwn profile='dev':
    docker compose -f {{ project_root }}/docker/compose.yml --profile {{ profile }} down
