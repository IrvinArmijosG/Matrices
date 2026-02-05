#include <stdio.h>
#include <string.h>
#include <stdlib.h>
#include <locale.h>
#include <windows.h>

#define MAX_EST 3
#define CP_UTF8 65001

struct Estudiante {
    char nombre[50];
    int edad;
    char carrera[50];
};

int main() {
    setlocale(LC_ALL, "es_ES.UTF-8");
    SetConsoleOutputCP(CP_UTF8);
    SetConsoleCP(CP_UTF8);

    struct Estudiante estudiantes[MAX_EST];
    FILE *archivo;
    char linea[200];
    int contador = 0;
    char *token;

    archivo = fopen("datosinformacion.csv", "r");

    if (archivo == NULL) {
        printf("No se pudo abrir el archivo.\n");
        return 1;
    }

    // Leer encabezados
    fgets(linea, sizeof(linea), archivo);

    // Leer datos
    while (fgets(linea, sizeof(linea), archivo) != NULL && contador < MAX_EST) {

        token = strtok(linea, ",");
        strcpy(estudiantes[contador].nombre, token);

        token = strtok(NULL, ",");
        estudiantes[contador].edad = atoi(token);

        token = strtok(NULL, ",");
        token[strcspn(token, "\n")] = '\0';
        strcpy(estudiantes[contador].carrera, token);

        contador++;
    }

    fclose(archivo);

    for (int i = 0; i < contador; i++) {
        printf("Nombre: %s\n", estudiantes[i].nombre);
        printf("Edad: %d\n", estudiantes[i].edad);
        printf("Carrera: %s\n\n", estudiantes[i].carrera);
    }

    return 0;
}
