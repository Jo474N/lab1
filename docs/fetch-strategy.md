1- Fetch Strategy
Every association in the domain model (@ManyToOne, @OneToOne, @OneToMany, @ManyToMany) uses FetchType.LAZY:

- Skip unnecessary joins and queries: Eager loading can bloat SQL queries, trigger Cartesian products, or lead to N+1 query overhead when related data isn't needed.
- Load on demand: Associations are only fetched when accessed inside an active transaction, or explicitly when a query uses JOIN FETCH or an @EntityGraph.
- Note on @OneToOne (Reservation ↔ Contrat): Setting fetch = FetchType.LAZY makes it clear that loading one side shouldn't automatically pull the linked entity unless needed.

2- Cascade Strategy
Cascades follow the real business lifecycle of each entity so nothing gets deleted by mistake:

- CascadeType.PERSIST (Reservation → Vehicule, Maintenance → Vehicule): Lets a newly created vehicle get persisted along with a reservation or maintenance record during a persist call, without cascading deletes.
- CascadeType.ALL (Contrat → Paiement): Payments belong to the lifecycle of a contract, so lifecycle changes on Contrat propagate to its payments (kept in sync via ajouterPaiement and removePaiement).
- No CascadeType.REMOVE on independent entities (Vehicule, Agence, Client, Equipement, Reservation): Deleting a reservation or maintenance record should never delete a vehicle or an agency, keeping historical data and referential integrity intact.

3- Foreign Keys and Join Tables
- Foreign keys (snake_case): vehicule_id on reservation and maintenance, unique reservation_id on contrat, contrat_id on paiement, client_id on reservation, and agence_id on vehicule and employee.
- Join table (@ManyToMany): vehicle_equipment linking vehicule_id and equipement_id between Vehicule and Equipement.