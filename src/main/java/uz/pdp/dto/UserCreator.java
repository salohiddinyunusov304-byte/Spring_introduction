package uz.pdp.dto;

import java.util.UUID;

public record UserCreator(
        Integer id,
        String lastName,
        String firstName,
        Integer age
) {
}
