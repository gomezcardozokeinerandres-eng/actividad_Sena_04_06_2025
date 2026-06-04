//parametos nombrados
void mostrarUsuario({required String nombre, int edad = 0}) {
  print("Nombre: $nombre");
  print("Edad: $edad");
}

void main() {
  mostrarUsuario(nombre: "Juan", edad: 18);
}
