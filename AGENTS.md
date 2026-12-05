# Project Instructions & Engineering Rules

## 1. Workflow & Scope Control
- **Keep changes small and reviewable:** Implement features in small-to-medium, incremental steps so every diff is easy for a developer to review. Avoid massive single-shot rewrites.
- **Architecture gate for large changes:** Before implementing any change that touches **more than 5 files** or introduces high cognitive/structural complexity:
    1. Do **not** modify application code yet.
    2. Create or update `architecture.md` outlining the proposed design, affected files, data flow, and trade-offs.
    3. Stop and ask the developer for review and input.
    4. Discuss and refine `architecture.md` based on feedback, and only proceed with implementation once approved.

## 2. Testing Policy (Strict)
- **Do NOT write tests:** Do not generate unit tests, integration tests, test suites, or mock test scaffolding unless explicitly instructed in a future prompt. Focus purely on core application development.

## 3. Code Design & LLD Standards
- Apply sound Low-Level Design (LLD) principles:
    - **Single Responsibility & Separation of Concerns:** Keep controllers/handlers, business/service logic, and data access layers cleanly separated.
    - **Clean Interfaces & Modularity:** Depend on abstractions where appropriate, avoid tight coupling, and keep functions/classes cohesive and easy to reason about.
    - **Consistency:** Match existing naming conventions, folder structures, and error-handling patterns across the codebase.

## 4. Database & Migrations
- **Auto-generate DDL migrations:** Whenever you add, modify, or remove entities, columns, indexes, or constraints in the domain/entity model, always generate the corresponding database migration file in the project's `db/migration` directory (or existing migration path).
- **DDL only:** Migration files must contain **DDL commands only** (`CREATE`, `ALTER`, `DROP`, `INDEX`, etc.). Never include DML/seed data (`INSERT`, `UPDATE`, `DELETE`) in schema migration files unless explicitly asked.

## 5. Collaboration & Improvisation
- **Be selective with suggestions:** Do not nitpick or over-engineer minor details—no design is ever 100% perfect.
- **Speak up when it matters:** If you spot a critical flaw, bottleneck, or an opportunity for substantial architectural/LLD improvement, clearly propose it (and improvise where appropriate) with a brief rationale.
