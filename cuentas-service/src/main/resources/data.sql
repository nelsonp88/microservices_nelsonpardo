insert into cuenta (id_cliente, id_cuenta, numero, saldo_inicial, estado, tipo) values (10001, 20001, 64645456, 521000.00, 'A', 'Ahorros');
insert into cuenta (id_cliente, id_cuenta, numero, saldo_inicial, estado, tipo) values (10005, 20002, 5000000, 100000.00, 'A', 'CDT');
insert into cuenta (id_cliente, id_cuenta, numero, saldo_inicial, estado, tipo) values (10003, 20003, 1677656, 321000.00, 'A', 'Ahorros');
insert into cuenta (id_cliente, id_cuenta, numero, saldo_inicial, estado, tipo) values (10003, 20004, 4334554, 170000.00, 'A', 'Corriente');

insert into movimiento_cuenta (cuenta_id_cuenta, id_movimiento_cuenta, saldo, valor, fecha, tipo_movimiento) values (20001, 50001, 774750, 43000, current_date(), 'Consignacion');
insert into movimiento_cuenta (cuenta_id_cuenta, id_movimiento_cuenta, saldo, valor, fecha, tipo_movimiento) values (20001, 50002, 443000, 100000, current_date(), 'Retiro');
insert into movimiento_cuenta (cuenta_id_cuenta, id_movimiento_cuenta, saldo, valor, fecha, tipo_movimiento) values (20002, 50003, 76756700, 123000, current_date(), 'Consignacion');
insert into movimiento_cuenta (cuenta_id_cuenta, id_movimiento_cuenta, saldo, valor, fecha, tipo_movimiento) values (20002, 50004, 64600, 78000, current_date(), 'Apertura CDT');
insert into movimiento_cuenta (cuenta_id_cuenta, id_movimiento_cuenta, saldo, valor, fecha, tipo_movimiento) values (20002, 50005, 3554000, 32000, current_date(), 'Consignacion');
insert into movimiento_cuenta (cuenta_id_cuenta, id_movimiento_cuenta, saldo, valor, fecha, tipo_movimiento) values (20002, 50006, 7756000, 58400, current_date(), 'Retiro');
insert into movimiento_cuenta (cuenta_id_cuenta, id_movimiento_cuenta, saldo, valor, fecha, tipo_movimiento) values (20001, 50007, 264500, 35700, current_date(), 'Retiro');
insert into movimiento_cuenta (cuenta_id_cuenta, id_movimiento_cuenta, saldo, valor, fecha, tipo_movimiento) values (20001, 50008, 123000, 68700, current_date(), 'Consignacion');
insert into movimiento_cuenta (cuenta_id_cuenta, id_movimiento_cuenta, saldo, valor, fecha, tipo_movimiento) values (20001, 50009, 70000, 52000, current_date(), 'Retiro');
