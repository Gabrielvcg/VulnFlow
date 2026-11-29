-- Read-only PostgreSQL 16 catalog preflight for VulnFlow's 16.4 -> 16.16 plan.
-- Run against the intended database with: psql -X -v ON_ERROR_STOP=1 -f this-file
-- Do not include application rows or connection credentials in captured evidence.

BEGIN READ ONLY;
SET LOCAL statement_timeout = '5s';

SELECT current_database() AS database_name,
       current_setting('server_version') AS server_version,
       current_setting('server_version_num') AS server_version_num,
       current_setting('server_encoding') AS server_encoding;

SELECT e.extname AS extension_name,
       e.extversion AS extension_version,
       n.nspname AS extension_schema
FROM pg_extension AS e
JOIN pg_namespace AS n ON n.oid = e.extnamespace
ORDER BY e.extname;

SELECT count(*) AS partitioned_table_count
FROM pg_partitioned_table;

SELECT tn.nspname AS table_schema,
       t.relname AS table_name,
       ix.relname AS index_name,
       am.amname AS access_method,
       opc.opcname AS operator_class,
       key_column.ordinality AS key_position,
       CASE WHEN a.attnum IS NULL THEN '<expression>'
            ELSE format_type(a.atttypid, a.atttypmod)
       END AS indexed_type,
       a.atttypmod AS indexed_typmod,
       i.indisvalid AS index_valid,
       i.indisready AS index_ready,
       i.indislive AS index_live,
       pg_get_indexdef(ix.oid, key_column.ordinality::integer, true) AS key_definition
FROM pg_index AS i
JOIN pg_class AS t ON t.oid = i.indrelid
JOIN pg_namespace AS tn ON tn.oid = t.relnamespace
JOIN pg_class AS ix ON ix.oid = i.indexrelid
JOIN pg_am AS am ON am.oid = ix.relam
CROSS JOIN LATERAL unnest(i.indkey) WITH ORDINALITY AS key_column(attnum, ordinality)
JOIN LATERAL unnest(i.indclass) WITH ORDINALITY AS key_opclass(opclass_oid, ordinality)
  ON key_opclass.ordinality = key_column.ordinality
JOIN pg_opclass AS opc ON opc.oid = key_opclass.opclass_oid
LEFT JOIN pg_attribute AS a
  ON a.attrelid = i.indrelid AND a.attnum = key_column.attnum AND key_column.attnum > 0
WHERE key_column.ordinality <= i.indnkeyatts
  AND tn.nspname <> 'information_schema'
  AND tn.nspname <> 'pg_catalog'
ORDER BY tn.nspname, t.relname, ix.relname, key_column.ordinality;

SELECT n.nspname AS routine_schema,
       p.proname AS routine_name,
       p.probin AS shared_library
FROM pg_proc AS p
JOIN pg_namespace AS n ON n.oid = p.pronamespace
JOIN pg_language AS l ON l.oid = p.prolang
WHERE l.lanname = 'c'
  AND n.nspname <> 'pg_catalog'
ORDER BY n.nspname, p.proname;

SELECT d.datname AS database_name,
       d.datcollate AS database_collation,
       d.datctype AS database_ctype,
       d.datcollversion AS recorded_version,
       pg_database_collation_actual_version(d.oid) AS actual_version
FROM pg_database AS d
WHERE d.datname = current_database();

SELECT n.nspname AS collation_schema,
       c.collname AS collation_name,
       c.collprovider AS provider,
       c.collversion AS recorded_version,
       pg_collation_actual_version(c.oid) AS actual_version
FROM pg_collation AS c
JOIN pg_namespace AS n ON n.oid = c.collnamespace
WHERE c.collversion IS DISTINCT FROM pg_collation_actual_version(c.oid)
ORDER BY n.nspname, c.collname;

SELECT slot_name, plugin, slot_type, active, temporary
FROM pg_replication_slots
ORDER BY slot_type, slot_name;

SELECT name, setting
FROM pg_settings
WHERE name IN ('shared_preload_libraries', 'session_preload_libraries',
               'local_preload_libraries', 'output_plugin_libraries')
ORDER BY name;

SELECT count(*) AS logical_subscription_count
FROM pg_subscription;

ROLLBACK;
