package ru.skypro.homework.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUser {
    /**
     * Расхождения на стороне инструкции openapi.yaml
     * <p> Минимальный размер данного поля в {@link ru.skypro.homework.dto.Register} равен 2
     */
    @Size(min = 3, max = 10)
    private String firstName;
    /**
     * Расхождения на стороне инструкции openapi.yaml
     * <p> Минимальный размер данного поля в {@link ru.skypro.homework.dto.Register} равен 2
     */
    @Size(min = 3, max = 10)
    private String lastName;

    @Pattern(regexp = "\\+7\\s?\\(?\\d{3}\\)?\\s?\\d{3}-?\\d{2}-?\\d{2}")
    private String phone;

}

