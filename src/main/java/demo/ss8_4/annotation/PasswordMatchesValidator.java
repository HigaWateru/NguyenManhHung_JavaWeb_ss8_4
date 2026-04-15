package demo.ss8_4.annotation;

import demo.ss8_4.dto.RegisterDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchesValidator
        implements ConstraintValidator<PasswordMatches, RegisterDto> {

    @Override
    public boolean isValid(RegisterDto dto, ConstraintValidatorContext context) {
        if (dto == null) return true;
        String password = dto.getPassword();
        String confirm = dto.getConfirmPassword();
        if (password == null || confirm == null) return false;
        if (!password.equals(confirm)) return false;
        return true;
    }
}