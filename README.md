# Ledger Copilot

**A payments ledger built for correctness, with an AI operations assistant that can investigate but never move money.**

Ledger Copilot is a payments ledger service designed to move money between accounts with banking-grade correctness. It provides the foundation for an AI-powered operations assistant and an MCP server, both of which can inspect and investigate ledger activity but are strictly prohibited from initiating financial transactions.

## The Problem

Moving money is straightforward—until distributed systems get involved.

Two requests arrive at the same account concurrently. A client retries after a timeout. The service crashes after committing a transaction but before publishing its event. A consumer processes the same message twice. Or an AI agent is granted more authority than it should have.

Each scenario introduces a distinct failure mode:

- **Double-spend** — concurrent requests violate account balances.
- **Duplicate charge** — retries execute the same transaction more than once.
- **Lost event** — a committed transaction never reaches downstream consumers.
- **Duplicate side effect** — a consumer processes the same event multiple times.
- **Confused deputy** — an AI agent uses its access to perform an action beyond its intended authority.

## The Approach

Ledger Copilot addresses these failure modes through explicit architectural mechanisms, enforced boundaries, and automated tests.

Every critical guarantee is backed by a mechanism designed to preserve it—and a test that demonstrates it under failure conditions.

The result is a ledger where correctness is not assumed, retries are expected, failures are accounted for, and AI capabilities remain strictly separated from financial authority.