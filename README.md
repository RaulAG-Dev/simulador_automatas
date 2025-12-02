# Simulador de Autómatas

## Descripción del Proyecto
Este proyecto es una aplicación desarrollada en Java que permite la simulación de diversos autómatas y lenguajes formales estudiados en clase. La herramienta ofrece una interfaz basica manejada con javaFX para definir, configurar y probar el comportamiento de los diferentes tipos de automátas.

Los módulos incluidos son:
*   **Autómatas Finitos Deterministas (AFD)**
*   **Autómatas de Pila (AP)**
*   **Gramáticas Libres de Contexto (GLC)**
*   **Gramáticas Regulares**
*   **Máquinas de Turing**

---

## Desarrolladores:

+ Raul Emiliano Aguayo Avila
+ Eduardo Sebastian Calan Canche
+ Edwin Roberto Aguilar Caucih

---

# Manual de Usuario

## 1. Autómata Finito Determinista (AFD)

### Entradas requeridas:
- **Estados:** Lista de nombres de estados separados por comas (ej.: `q0,q1,q2`)
- **Alfabeto:** Cadena de símbolos válidos (ej.: `01`)
- **Estado inicial:** Estado donde inicia la simulación (ej.: `q0`)
- **Estados finales:** Estados de aceptación separados por comas (ej.: `q2`)
- **Transiciones:** Reglas en formato `Origen,Simbolo,Destino` por línea (ej.: `q0,0,q1`)

### Uso:
1. Ingrese la configuración en los campos correspondientes
2. Clic en **Crear AFD** para inicializar
3. Escriba una cadena en **Cadena de prueba**
4. Clic en **Probar cadena** para verificar si es aceptada o rechazada

### Ejemplo:
**Objetivo:** Aceptar cadenas binarias que terminan en `1`  
- Estados: `q0,q1`
- Alfabeto: `01`
- Estado inicial: `q0`
- Estados finales: `q1`
- Transiciones:
```

q0,0,q0
q0,1,q1
q1,0,q0
q1,1,q1

```
- Cadena de prueba: `101` (Debe ser **aceptada**)

---

## 2. Autómata de Pila (AP)

### Entradas requeridas:
- **Estados:** Lista de estados separados por comas
- **Alfabeto de entrada:** Símbolos válidos para la cadena de entrada (ej.: `ab`)
- **Alfabeto de pila:** Símbolos válidos dentro de la pila (ej.: `aZ`)
- **Estado inicial:** Estado de inicio (ej.: `q0`)
- **Símbolo inicial de pila:** Carácter inicial en pila (ej.: `Z`)
- **Estados finales:** Estados de aceptación (ej.: `q2`)
- **Transiciones:** En formato `Origen,Entrada,Pop,Destino,Push`. Vacío para épsilon (ej.: `q0,a,Z,q0,AZ`)

### Uso:
1. Configure los parámetros solicitados
2. Defina transiciones cuidadosamente
3. Ejecute la simulación con una cadena

### Ejemplo:
**Objetivo:** Aceptar cadenas de la forma `aⁿ bⁿ` (mismo número de `a` seguidas de `b`)  
- Estados: `q0,q1,q2`
- Alfabeto entrada: `ab`
- Alfabeto pila: `aZ`
- Estado inicial: `q0`
- Símbolo inicial pila: `Z`
- Estados finales: `q2`
- Transiciones:
```

q0,a,Z,q0,aZ
q0,a,a,q0,aa
q0,b,a,q1,
q1,b,a,q1,
q1,,Z,q2,Z

```
- Cadena: `aaabbb` (Debe ser **aceptada**)

---

## 3. Gramática Libre de Contexto (GLC)

### Entradas requeridas:
- **Símbolo inicial:** No terminal de inicio (ej.: `S`)
- **Producciones:** Reglas en formato `NoTerminal -> producción`

### Uso:
1. Defina el símbolo inicial
2. Agregue producciones una por una
3. Ingrese la cadena objetivo
4. El sistema buscará una derivación válida

### Ejemplo:
**Objetivo:** Generar palíndromos de `a` y `b`  
- Símbolo inicial: `S`
- Producciones:
```

S -> aSa
S -> bSb
S -> a
S -> b
S ->

```
- Cadena: `aba` → derivación: `S → aSa → aba`

---

## 4. Gramática Regular

### Entradas requeridas:
- **Símbolo inicial**
- **Producciones:** Normalmente `A -> aB` o `A -> a`

### Uso:
1. Configure la gramática
2. Ingrese cadena a evaluar
3. El sistema determinará si pertenece al lenguaje

### Ejemplo:
**Objetivo:** Aceptar cadenas que inician con `a` y terminan con `b`  
- Símbolo inicial: `S`
- Producciones:
```

S -> aB
B -> b
B -> aB
B -> bB

```
- Cadena: `aab` (Debe ser **válida**)

---

## 5. Máquina de Turing

### Entradas requeridas:
- **Estados**
- **Alfabeto de cinta:** Ej.: `01_`
- **Estado inicial**
- **Estados de aceptación**
- **Transiciones:** `Origen,Lectura,Destino,Escritura,Dirección (L/R)`  
Ej.: `q0,0,q1,1,R`

### Uso:
1. Defina la tabla completa de transiciones
2. Ingrese la cinta inicial
3. Ejecute la simulación
4. El sistema mostrará el resultado y los pasos

### Ejemplo:
**Objetivo:** Invertir bits (`0→1`, `1→0`) y detenerse al final  
- Estados: `q0,q1`
- Alfabeto cinta: `01_`
- Inicial: `q0`
- Aceptación: `q1`
- Transiciones:
```

q0,0,q0,1,R
q0,1,q0,0,R
q0,*,q1,*,L

````
- Cinta inicial: `101` → resultado final: `010`

