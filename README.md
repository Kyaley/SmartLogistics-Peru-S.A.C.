# SmartLogistics Express - Diseño de Patrones

Sistema de gestión logística y envíos en Java 17 + Swing, con persistencia en XML.
No usa librerías externas.

## Cómo abrirlo en NetBeans
1. File -> Open Project -> seleccionar la carpeta `SmartLogisticsExpress`.
2. Esperar a que NetBeans cargue el proyecto.
3. Clic derecho en el proyecto -> Run . Clase principal: `com.smartlogistics.Main`.

Si NetBeans usa otro JDK: Tools -> Java Platforms, o clic derecho en el proyecto -> Properties -> Build -> Compile.

Los archivos `data/usuarios.xml` y `data/envios.xml` se crean solos en la carpeta del proyecto.

## Usuarios de prueba
Usuarios

admin
Clave:
admin123
Rol:
Administrador

operador
Clave:
oper123
Rol:
Operador

cliente
Clave:
cli123
Rol:
Cliente

cliente2
Clave:
cli123
Rol:
Cliente

## Estructura (capas)
- `ui`          : Vista Swing
- `controller`  : Controladores (GRASP)
- `service`     : Reglas de negocio
- `model`       : Dominio
- `repository`  : DAO (interfaces + XML)
- `patrones`    : singleton, factory (Abstract Factory), builder, composite, decorator, adapter, facade
