SHELL := /bin/bash

ROOT_DIR := $(CURDIR)
STACK_SCRIPT := $(ROOT_DIR)/scripts/kafka-stack.sh

.PHONY: help up down restart logs ps run-producer run-consumer

help:
	@echo "Usage: make <target>"
	@echo ""
	@echo "Stack targets:"
	@echo "  make up          Start Kafka stack"
	@echo "  make down        Stop Kafka stack"
	@echo "  make restart     Restart Kafka stack"
	@echo "  make logs        Follow stack logs"
	@echo "  make ps          Show stack status"
	@echo ""
	@echo "App targets:"
	@echo "  make run-consumer    Run consumer app"
	@echo "  make run-producer    Run producer app"

up:
	@$(STACK_SCRIPT) up

down:
	@$(STACK_SCRIPT) down

restart:
	@$(STACK_SCRIPT) restart

logs:
	@$(STACK_SCRIPT) logs

ps:
	@$(STACK_SCRIPT) ps

run-consumer:
	@cd "$(ROOT_DIR)/kafka-consumer" && ./gradlew bootRun

run-producer:
	@cd "$(ROOT_DIR)/kafka-producer" && ./gradlew bootRun

