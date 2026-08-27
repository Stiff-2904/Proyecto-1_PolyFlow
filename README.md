
**Proyecto 1 - PolyFlow**
**Equipo:** Joslyn Cedeño Cerdas, Alberth Fernandez Porras

## Descripción

**PolyFlow** integra cuatro lenguajes de programación de diferentes paradigmas (BASIC-256, Fortran, Java y C++)
para procesar datos de estaciones ambientales. Cada etapa del pipeline se comunica por contratos de interfaz
definidos (archivos CSV/TXT).

## ️ Arquitectura del Pipeline
┌─────────────────────────────────────────────────────────────────┐
│ PIPELINE POLYGLOTA                                              │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│ datos_entrada.csv                                               │
│        ↓                                                        │
│ ┌──────────────┐                                                │
│ │ BASIC-256    │ Paradigma Imperativo                           │
│ │ Limpieza y   │ • Ciclos, decisiones, variables                │
│ │ Validación   │ • Validación de rangos                         │
│ └──────────────┘                                                │
│        ↓                                                        │
│ datos_limpios.csv                                               │
│        ↓                                                        │
│ ┌──────────────┐                                                │
│ │ FORTRAN      │ Paradigma Procedural                           │
│ │ Procesamiento│ • Cálculo numérico                             │
│ │ Numérico     │ • Arrays y tipos derivados                     │
│ └──────────────┘                                                │
│        ↓                                                        │
│ metricas.csv                                                    │
│        ↓                                                        │
│ ┌──────────────┐                                                │
│ │ JAVA         │ Paradigma Orientado a Objetos                  │
│ │ Motor de     │ • Herencia y polimorfismo                      │
│ │ Reglas       │ • Parser y gramática                           │
│ └──────────────┘                                                │
│        ↓                                                        │
│ alertas.txt                                                     │
│        ↓                                                        │
│ ┌──────────────┐                                                │
│ │ C++          │ Paradigma OOP + Procedural                     │
│ │ Verificación │ • Checksum                                     │
│ │ Integridad   │ • Operaciones bitwise (XOR)                    │
│ └──────────────┘                                                │
│        ↓                                                        │
│ resultado_final.txt                                             │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘


## Estructura del Proyecto
Proyecto-1_PolyFlow/
│
├── basic/
│ ├── limpieza.bas        # Etapa 1: Validación de datos
│ └── datos_entrada.csv   # Datos originales
│
── fortran/
│ ├── metricas.f90        # Etapa 2: Cálculos numéricos
│ └── datos_limpios.csv   # Salida de BASIC-256
│
├── java/
│ ├── ReglasAlertas.java  # Etapa 3: Motor de reglas
│ ├── reglas.txt          # Archivo de reglas (gramática)
│ ├── metricas.csv        # Salida de Fortran
│ └── alertas.txt         # Salida de Java
│
├── cpp/
│ ├── integridad.cpp      # Etapa 4: Verificación
│ ├── alertas.txt         # Entrada desde Java
│ └── resultado_final.txt # Salida final
|
├── md/
│ ├── gramatica.md # Gramática del lenguaje
│ ├── diagrama_arquitectura.png # Diagrama del sistema
│ └── informe_tecnico.md # Informe técnico
│
├── run_pipeline.bat # Script de automatización (Windows)
├── README.md # Este archivo


## Requisitos

### Software Necesario
- **BASIC-256** v2.1.0 o superior
- **gfortran**  (compilador de Fortran)
- **Java JDK**  11 o superior
- **c++**       (compilador C++17 o superior)
- **Git**       (control de versiones)

### Verificación de Instalación
Ejecución Manual (Paso a Paso)
Etapa 1: BASIC-256
Abrir BASIC-256
Ejecutar el programa
Se generará: datos_limpios.csv

Etapa 2: Fortran
gfortran -o metricas metricas.f90
./metricas
Se generará: metricas.csv

Etapa 3: Java
java ReglasAlertas
Se generará: alertas.txt

Etapa 4: C++
Se generará: resultado_final.txt

### Gramática del Lenguaje de Reglas
<regla> ::= <identificador> <operador> <numero>

<identificador> ::= "TEMP_MAX"
                  | "TEMP_MIN"
                  | "TEMP_PROM"
                  | "PRECIP_TOTAL"
                  | "VIENTO_MAX"
                  | "VIENTO_PROM"
                  | "BATERIA_PROM"

<operador> ::= ">" | "<" | ">=" | "<=" | "="

<numero> ::= <digito> {<digito>} ["." <digito> {<digito>}]

<digito> ::= "0" | "1" | "2" | "3" | "4" | "5" | "6" | "7" | "8" | "9"


### Jerarquía de Clases (Java)
                    ┌─────────────┐
                    │   Regla     │ (abstracta)
                    │             │
                    │ -id: String │
                    │ -valor: int │
                    │             │
                    │ +evaluar()  │
                    └──────┬──────┘
                           │
         ┌─────────────────┼─────────────────┐
         │                 │                 │
         ▼                 ▼                 ▼
┌──────────────┐  ┌──────────────┐  ┌──────────────┐
│ReglaTempera- │  │ReglaPrecip-  │  │ReglaViento   │
│    tura      │  │  itacion     │  │              │
└──────────────┘  └──────────────┘  └──────────────┘
         │
         ▼
┌──────────────┐
│ReglaBateria  │
│              │
└──────────────┘
Polimorfismo: Todas las clases heredan de Regla e implementan el
método evaluar(Metricas) de forma específica según el tipo de métrica.

### Detalles de Implementación

Etapa 1: BASIC-256 (Imperativo)
Responsabilidades:
Lectura secuencial de CSV
Validación de campos obligatorios
Verificación de rangos numéricos
Filtrado de registros inválidos
Escritura de datos normalizados
Paradigma: Imperativo con ciclos, decisiones y cambio de estado

Etapa 2: Fortran (Procedural)
Responsabilidades:
Agrupamiento de datos por estación
Cálculo de estadísticas descriptivas
Uso de tipos derivados
Manejo de arrays estáticos
Paradigma: Procedural con énfasis en cálculo numérico eficiente

Etapa 3: Java (Orientado a Objetos)
Responsabilidades:
Parser del archivo de reglas
Evaluación polimórfica de condiciones
Generación de alertas
Trazabilidad del proceso
Paradigma: Orientado a Objetos con herencia y polimorfismo
Características:
Clase abstracta Regla
Subclases especializadas
Método evaluar() polimórfico
Gramática definida en BNF

Etapa 4: C++ (OOP + Procedural)
Responsabilidades:
Lectura de alertas
Asignación de valores numéricos
Cálculo de checksum (suma + XOR)
Verificación de integridad
Paradigma: Mixto (OOP para estructura + Procedural para operaciones)
Operaciones de bajo nivel:
Operaciones bitwise (XOR)
Aritmética de enteros
Control preciso de memoria


Flujo de Ejecución Completo (ejemplo generico)
1. datos_entrada.csv
   ↓
2. BASIC-256 filtra registros inválidos
   ↓
   datos_limpios.csv
   ↓
3. Fortran calcula métricas por estación
   ↓
   metricas.csv
   ↓
4. Java evalúa reglas sobre métricas
   ↓
   alertas.txt
   ↓
5. C++ calcula checksum de integridad
   ↓
   resultado_final.txt