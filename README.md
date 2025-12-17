# Conversor de Monedas

Aplicación simple para convertir entre diferentes monedas usando tasas de cambio actuales.

## Monedas Soportadas

- Dólar USD
- Peso Argentino ARS
- Real Brasileño BRL
- Peso Colombiano COP

## Requisitos

- Java 17 o superior
- Gson 2.8.9 o superior

## Instalación

1. Descargar la dependencia Gson y agregarla al classpath del proyecto
2. Compilar: `javac src/*.java`
3. Ejecutar: `java -cp src Principal`

## Uso

1. Ejecutar el programa
2. Seleccionar una opción del menú (1-7)
3. Ingresar la cantidad a convertir
4. El programa mostrará el resultado con la tasa de cambio actual

## API

Utiliza ExchangeRate-API para obtener tasas de cambio en tiempo real.
