#include <stdio.h>

int main() {
    FILE *archivo;
    char linea[200];

    archivo = fopen("datosinformacion.csv", "rb"); // 👈 OJO: rb

    if (archivo == NULL) {
        printf("No se pudo abrir el archivo\n");
        return 1;
    }

    while (fgets(linea, 200, archivo)) {
        printf("LINEA LEIDA: ");
        for (int i = 0; linea[i] != '\0'; i++) {
            printf("[%02X] ", (unsigned char)linea[i]);
        }
        printf("\nTEXTO: %s\n\n", linea);
    }

    fclose(archivo);
    return 0;
}
