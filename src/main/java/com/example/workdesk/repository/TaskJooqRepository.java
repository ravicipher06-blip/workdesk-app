package com.example.workdesk.repository;

import org.jooq.DSLContext;
import org.jooq.Record;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaskJooqRepository {

    private final DSLContext dsl;

    public TaskJooqRepository(DSLContext dsl) {
        this.dsl = dsl;
    }

    // GET ALL NOT DELETED
    public List<Record> findAllActive() {
        return dsl.select()
                .from("tasks")
                .where("deleted = false")
                .fetch();
    }

    // GET BY ID
    public Record findById(Long id) {
        return dsl.select()
                .from("tasks")
                .where("id = ?", id)
                .fetchOne();
    }

    // INSERT
    public Long insert(String title, String desc, String status) {

        return dsl.insertInto(org.jooq.impl.DSL.table("tasks"))
                .columns(
                        org.jooq.impl.DSL.field("title"),
                        org.jooq.impl.DSL.field("description"),
                        org.jooq.impl.DSL.field("status"),
                        org.jooq.impl.DSL.field("deleted")
                )
                .values(title, desc, status, false)
                .returning(org.jooq.impl.DSL.field("id", Long.class))
                .fetchOne()
                .getValue(org.jooq.impl.DSL.field("id", Long.class));
    }

    // UPDATE
    public void update(Long id, String title, String desc, String status) {

        dsl.execute(
                "update tasks set title=?, description=?, status=? where id=?",
                title, desc, status, id
        );
    }

    // SOFT DELETE
    public void delete(Long id) {
        dsl.execute(
                "update tasks set deleted=true where id=?",
                id
        );
    }
}
