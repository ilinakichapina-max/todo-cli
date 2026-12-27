# To-Do CLI

Консольный менеджер задач на Java 17 (Maven, JUnit 5).

## Команды приложения
- `add "текст"` — добавить задачу
- `list` — показать список задач
- `remove <id>` — удалить задачу

## Сборка
```bash
mvn -B clean verify
Docker-образ
Образ публикуется в GitHub Container Registry:
ghcr.io/ilinakichapina-max/todo-cli

Тег — immutable SHA (например, sha-cef854f).

Скачать и запустить
bash
docker pull ghcr.io/ilinakichapina-max/todo-cli:sha-cef854f
docker run --rm ghcr.io/ilinakichapina-max/todo-cli:sha-cef854f add "Проверить Docker"
docker run --rm ghcr.io/ilinakichapina-max/todo-cli:sha-cef854f list
list
 в новом контейнере выводит пустой список: задачи хранятся в памяти и не сохраняются между запусками.

CI/CD
Pipeline: .github/workflows/ci-cd.yml
Триггеры: push / pull_request в main
Джобы: build-and-test (Maven, тесты, JAR-артефакт) и docker-build-push (multistage Docker, публикация в GHCR).
