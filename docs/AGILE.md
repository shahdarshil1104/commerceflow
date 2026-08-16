# Agile Delivery Notes

## Product goal
Provide a reliable retail backend that allows customers and associates to manage products, inventory and orders without overselling stock.

## Example user stories
- As a customer, I want to place an order only when inventory is available so I do not receive a false confirmation.
- As an associate, I want to update stock counts so online availability reflects store inventory.
- As a support agent, I want to retrieve an order by ID so I can help customers quickly.

## Two-sprint plan
Sprint 1: product/customer APIs, persistence, validation, inventory endpoints.
Sprint 2: transactional order workflow, tests, Docker, CI/CD and Kubernetes deployment manifests.

## Definition of done
Code compiles, unit/controller tests pass, API returns validated responses, Docker image builds, and CI runs on every pull request.
