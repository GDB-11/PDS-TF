# Caso 03 - Prueba de carga con JMeter

`GET https://jsonplaceholder.typicode.com/posts` con 50 usuarios, ramp-up de 10 s y loop de 2 (100 peticiones).

## Instalación

Requiere Java. Descargar [Apache JMeter 5.6.3](https://archive.apache.org/dist/jmeter/binaries/apache-jmeter-5.6.3.tgz), descomprimir y agregar su carpeta `bin/` al `PATH`. Verificar con `jmeter --version`.

## Ejecución

Desde esta carpeta. El listener escribe en `resultados/resultados.jtl` y **agrega** al archivo si ya existe, así que hay que moverlo o borrarlo antes de volver a ejecutar.

```sh
# Interfaz gráfica (luego Run > Start y abrir View Results Tree)
jmeter -t caso-03.jmx

# Línea de comandos
jmeter -n -t caso-03.jmx
```

## Resultados

Ejecución del 16/12/2026 en modo GUI. Datos crudos en [`resultados/resultados.jtl`](resultados/resultados.jtl).

| Métrica | Valor |
|---|---|
| Peticiones | 100 |
| Exitosas (HTTP 200) | 100 |
| Errores | 0 % |
| Tiempo promedio | 205 ms |
| Tiempo mínimo | 105 ms |
| Tiempo máximo | 400 ms |
| Percentil 90 | 303 ms |
| Duración total | 10,2 s |
| Throughput | 9,84 req/s |

## Capturas

### Configuración

![Test Plan](capturas/01-test-plan.png)
![Thread Group](capturas/02-thread-group.png)
![HTTP Request](capturas/03-http-request.png)

### Resultados

![View Results Tree - Sampler result](capturas/04-resultados-tree-request.png)
![View Results Tree - Response body](capturas/05-resultados-tree-response.png)
