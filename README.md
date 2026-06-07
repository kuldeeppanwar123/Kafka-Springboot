# Learn Kafka (Spring Boot)

This repository contains two sibling Spring Boot apps:

- `kafka-producer`
- `kafka-consumer`

It also includes a Docker Compose stack for local Kafka infra:

- Zookeeper
- Kafka
- Kafka UI

## Prerequisites

- Docker with Compose plugin (`docker compose`)

## Start local Kafka stack

```bash
./scripts/kafka-stack.sh up
```

or with Makefile:

```bash
make up
```

Kafka UI: `http://localhost:8080`

## Stop local Kafka stack

```bash
./scripts/kafka-stack.sh down
```

or:

```bash
make down
```

## Useful commands

```bash
./scripts/kafka-stack.sh ps
./scripts/kafka-stack.sh logs
./scripts/kafka-stack.sh restart
```

or:

```bash
make ps
make logs
make restart
```

## Run Spring apps

```bash
make run-consumer
make run-producer
```

## Notes

- Spring apps can continue using broker `localhost:9092` when running on host.
- Compose uses `restart: unless-stopped`, so containers auto-restart after Docker/host reboot unless you stopped them manually.

