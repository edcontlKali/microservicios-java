# Ejemplo de genericos en Java

Este proyecto muestra como transportar datos tipados por varias capas sin
perder la seguridad de tipos.

## Jerarquia de VO

```text
BaseVO
  └── PadreVO
        └── LibroVO

BaseVO
  └── PayloadRequestVO<T extends PadreVO>
```

`PayloadRequestVO<T extends PadreVO>` extiende `BaseVO` y limita su tipo `T` a
clases que hereden de `PadreVO`. Por eso, `PayloadRequestVO<LibroVO>` es valido,
pero `PayloadRequestVO<String>` no compila.

## Contrato por capas

```text
Consumidor (MiClase)
  -> LibroControlador
  -> Servicio<LibroVO> (interfaz)
  -> LibroServicio (implementacion)
  -> Repositorio<LibroVO> (interfaz)
  -> LibroRepositorio (implementacion)
```

- `Repositorio<T extends PadreVO>` define operaciones reutilizables para VO
  descendientes de `PadreVO`.
- `Servicio<T extends PadreVO>` recibe y devuelve
  `PayloadRequestVO<T>`. La interfaz obliga a sus consumidores a proporcionar
  una solicitud con el mismo tipo de dato.
- `LibroServicio implements Servicio<LibroVO>` fija `T` como `LibroVO`; ya no
  puede procesar accidentalmente un VO de otra clase.
- `LibroControlador` recibe `Servicio<LibroVO>` y solicita
  `PayloadRequestVO<LibroVO>`, de modo que el contrato tambien queda visible
  para quien llama a esta capa.

El ejemplo ejecutable esta en `app/MiClase.java`. Se puede correr con:

```sh
./mvnw package
java -cp target/classes mx.com.miempresa.pruebas.app.MiClase
```
