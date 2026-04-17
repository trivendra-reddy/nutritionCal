# Workspace

## Overview

pnpm workspace monorepo using TypeScript. Each package manages its own dependencies.
Also includes a Java Spring Boot application for the Protein Calculator.

## Stack

- **Monorepo tool**: pnpm workspaces
- **Node.js version**: 24
- **Package manager**: pnpm
- **TypeScript version**: 5.9
- **API framework**: Express 5
- **Database**: PostgreSQL + Drizzle ORM
- **Validation**: Zod (`zod/v4`), `drizzle-zod`
- **API codegen**: Orval (from OpenAPI spec)
- **Build**: esbuild (CJS bundle)

## Key Commands

- `pnpm run typecheck` — full typecheck across all packages
- `pnpm run build` — typecheck + build all packages
- `pnpm --filter @workspace/api-spec run codegen` — regenerate API hooks and Zod schemas from OpenAPI spec
- `pnpm --filter @workspace/db run push` — push DB schema changes (dev only)
- `pnpm --filter @workspace/api-server run dev` — run API server locally

See the `pnpm-workspace` skill for workspace structure, TypeScript setup, and package details.

## Protein Calculator (Java)

A full-stack protein intake calculator with:
- **Backend**: Java 19 + Spring Boot 3.2 (Maven)
- **Frontend**: Vanilla JavaScript + HTML served as static files from Spring Boot
- **Location**: `artifacts/protein-java/`
- **Port**: 8080

### Features
- Calculates daily protein needs based on age, weight, activity level, and goal
- Supports kg and lbs weight units
- Age-group adjustments (youth, young adult, adult, middle-aged, older adult)
- Activity multipliers (sedentary to very active)
- Goal-based adjustments (lose weight, maintain, gain muscle, athletic performance)

### Key Files
- `artifacts/protein-java/pom.xml` — Maven build config
- `artifacts/protein-java/src/main/java/com/protein/calculator/` — Java source
  - `ProteinCalculatorApplication.java` — Spring Boot entry point
  - `controller/ProteinController.java` — REST API endpoints (`POST /api/calculate`, `GET /api/health`)
  - `service/ProteinCalculatorService.java` — Protein calculation logic
  - `model/ProteinRequest.java` / `ProteinResult.java` — Data models
- `artifacts/protein-java/src/main/resources/static/index.html` — Frontend (HTML + JS)

### Workflow
- Workflow name: "Protein Calculator (Java)"
- Command: `cd artifacts/protein-java && PORT=8080 mvn spring-boot:run -q`
