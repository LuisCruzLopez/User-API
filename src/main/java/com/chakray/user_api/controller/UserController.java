package com.chakray.user_api.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chakray.user_api.model.User;
import com.chakray.user_api.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/users")
@Tag(name = "User API", description = "API para la gestión de usuarios")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/sorted")
    @Operation(summary = "Obtiene los usuarios", description = "Recupera una lista de todos los usuarios, opcionalmente ordenados por un atributo especificado.")
    @ApiResponse(responseCode = "200", description = "Lista de usuarios recuperada exitosamente")
    @ApiResponse(responseCode = "400", description = "Parámetro de ordenamiento inválido")
    @Parameter(name = "sortedBy", description = "Campo por el cual ordenar (email,id,name,phone,tax_id,createdAt)")
    public List<User> getUsers(@RequestParam(required = false) String sortedBy) {
        return userService.getUserSortBy(sortedBy);
    }

    @GetMapping("/filtered")
    @Operation(summary = "Filtrar usuarios", description = "Recupera una lista de usuarios filtrados por un atributo, operador y valor especificados.")
    @ApiResponse(responseCode = "200", description = "Lista de usuarios obtenida exitosamente")
    @ApiResponse(responseCode = "400", description = "Formato de filtro o parámetros inválidos")
    @Parameter(name = "filter", description = "Filtro en el formato atributo+operador+valor. Operadores: co, eq, sw, ew", example = "name+co+user", in = ParameterIn.QUERY)
    public ResponseEntity<?> filterUsers(@RequestParam(required = false) String filter) {
        try {
            List<User> users = userService.getUsersByFiltered(filter);
            return ResponseEntity.ok(users);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo usuario", description = "Crea un nuevo usuario con los datos proporcionados.")
    @ApiResponse(responseCode = "200", description = "Usuario creado exitosamente")
    @ApiResponse(responseCode = "400", description = "Datos de usuario inválidos")
    @Parameter(name = "user", description = "Datos del usuario a crear", required = true)
    public ResponseEntity<?> createUser(@RequestBody User user) {
        try {
            User createdUser = userService.createUser(user);
            return ResponseEntity.ok(createdUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Actualizar usuario", description = "Actualiza parcialmente un usuario existente identificado por su ID.")
    @ApiResponse(responseCode = "200", description = "Usuario actualizado exitosamente")
    @ApiResponse(responseCode = "400", description = "Datos de usuario inválidos")
    @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    @Parameter(name = "id", description = "ID del usuario a actualizar", required = true)
    @Parameter(name = "user", description = "Datos del usuario a actualizar", required = true)
    public ResponseEntity<?> updateUser(@PathVariable UUID id, @RequestBody User user) {
        try {
            User updatedUser = userService.updateUser(id, user);
            return ResponseEntity.ok(updatedUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("error");
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar usuario", description = "Elimina un usuario existente identificado por su ID.")
    @ApiResponse(responseCode = "200", description = "Usuario eliminado exitosamente")
    @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    @Parameter(name = "id", description = "ID del usuario a eliminar", required = true)
    public ResponseEntity<?> deleteUser(@PathVariable UUID id) {
        try {
            boolean deleted = userService.deleteUser(id);
            if (!deleted) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok().body("User deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("error");
        }
    }

}
