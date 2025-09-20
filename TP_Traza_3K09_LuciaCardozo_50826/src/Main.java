import Entidades.*;
import Repositorio.InMemoryRepository;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();

        System.out.println("Trabajo Practico de traza");

        Pais argentina = Pais.builder()
                .Nombre("Argentina")
                .build();

        Provincia provincia1 = Provincia.builder()
                .Nombre("Buenos Aires")
                .pais(argentina)
                .build();

        Localidad caba = Localidad.builder()
                .Nombre("CABA")
                .provincia(provincia1)
                .build();

        Domicilio domicilio1 = Domicilio.builder()
                .Calle("San Martin")
                .Numero(123)
                .cp(5507)
                .localidad(caba)
                .build();

        Localidad laPlata = Localidad.builder()
                .Nombre("La Plata")
                .provincia(provincia1)
                .build();

        Domicilio domicilio2 = Domicilio.builder()
                .Calle("Aristides")
                .Numero(456)
                .cp(5508)
                .localidad(laPlata)
                .build();

        Provincia provincia2 = Provincia.builder()
                .Nombre("Córdoba")
                .pais(argentina)
                .build();

        Localidad cordobaCapital = Localidad.builder()
                .Nombre("Córdoba Capital")
                .provincia(provincia2)
                .build();

        Domicilio domicilio3 = Domicilio.builder()
                .Calle("Sarmiento")
                .Numero(31)
                .cp(3506)
                .localidad(cordobaCapital)
                .build();

        Localidad carlosPaz = Localidad.builder()
                .Nombre("Villa Carlos Paz")
                .provincia(provincia2)
                .build();

        Domicilio domicilio4 = Domicilio.builder()
                .Calle("Belgrano")
                .Numero(45)
                .cp(3467)
                .localidad(carlosPaz)
                .build();

        Sucursal sucursal1 = Sucursal.builder()
                .Nombre("Sucursal 1")
                .HorarioApertura(LocalTime.of(8,0))
                .HorarioCierre(LocalTime.of(19,0))
                .domicilio(domicilio1)
                .build();

        Sucursal sucursal2 = Sucursal.builder()
                .Nombre("Sucursal 2")
                .HorarioApertura(LocalTime.of(8,0))
                .HorarioCierre(LocalTime.of(19,0))
                .domicilio(domicilio2)
                .build();

        Sucursal sucursal3 = Sucursal.builder()
                .Nombre("Sucursal 3")
                .HorarioApertura(LocalTime.of(8,0))
                .HorarioCierre(LocalTime.of(19,0))
                .domicilio(domicilio3)
                .build();

        Sucursal sucursal4 = Sucursal.builder()
                .Nombre("Sucursal 4")
                .HorarioApertura(LocalTime.of(8,0))
                .HorarioCierre(LocalTime.of(19,0))
                .domicilio(domicilio4)
                .build();

        Empresa empresa1 = Empresa.builder()
                .Id(1L)
                .Nombre("Banco Nacion")
                .cuit(2345)
                .Logo("Empresa 1")
                .RazonSocial("Razon Social 1")
                .sucursales(new HashSet<>(Set.of(sucursal1, sucursal2)))
                .build();

        sucursal1.setEmpresa(empresa1);
        sucursal2.setEmpresa(empresa1);

        Empresa empresa2 = Empresa.builder()
                .Id(2L)
                .Nombre("Santander Rio")
                .cuit(6789)
                .Logo("Empresa 2")
                .RazonSocial("Razon Social 2")
                .sucursales(new HashSet<>(Set.of(sucursal3, sucursal4)))
                .build();

        sucursal3.setEmpresa(empresa2);
        sucursal4.setEmpresa(empresa2);

        empresaRepository.save(empresa1);
        empresaRepository.save(empresa2);

        //Mostrar todas las empresas
        System.out.println("Mostrando todas las empresas: ");
        List<Empresa> todasLasEmpresas = empresaRepository.findAll();
        todasLasEmpresas.forEach(System.out::println);

        //Buscar empresa2 por su ID
        Optional<Empresa> empresaEncontrada = empresaRepository.findById(2L);
        empresaEncontrada.ifPresent(e -> System.out.println("Empresa encontrada por ID 2: " + e));

        //Buscar empresa1 por su nombre
        List<Empresa> empresasPorNombre = empresaRepository.genericFindByField("nombre", "Banco Nacion");
        System.out.println("Empresas con nombre 'Banco Nacion':");
        empresasPorNombre.forEach(System.out::println);



        //Actualizar cuit de una Empresa
        Optional<Empresa> actualizada = empresaRepository.findById(empresa2.getId())
                .flatMap(e -> {
                    e.setCuit(9001);
                    return empresaRepository.genericUpdate(e.getId(), e); // Optional directamente
                });

        actualizada.ifPresent(e ->
                System.out.println("Empresa actualizada: " + e.getNombre() + " | CUIT: " + e.getCuit())
        );

        System.out.println("Todas las empresas después de la actualización:");
        List<Empresa> empresasActualizadas = empresaRepository.findAll();
        empresasActualizadas.forEach(System.out::println);


        //Eliminar empresa1 por su ID
        empresaRepository.genericDelete(1L);
        Optional<Empresa> empresaEliminada = empresaRepository.findById(1L);
        if (empresaEliminada.isEmpty()) {
            System.out.println("La empresa con ID 1 ha sido eliminada.");
        }

        System.out.println("Todas las empresas después de la eliminación:");
        List<Empresa> empresasRestantes = empresaRepository.findAll();
        empresasRestantes.forEach(System.out::println);
    }
}