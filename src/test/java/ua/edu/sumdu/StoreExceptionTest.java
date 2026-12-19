package ua.edu.sumdu;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StoreExceptionTest {

    @Test
    void shouldThrowObjectNotFoundExceptionWhenDeletingNonExistingObject() {
        Store store = new Store("Тест", "Тестова адреса");
        Phone phone = new ClassicPhone("Samsung", "S21", 25000, 2021, 128);

        assertThrows(ObjectNotFoundException.class, () -> {
            store.delete(phone);
        });
    }

    @Test
    void shouldThrowInvalidFieldValueExceptionWhenSettingEmptyBrand() {
        assertThrows(InvalidFieldValueException.class, () -> {
            Phone phone = new ClassicPhone("", "S21", 25000, 2021, 128);
        });
    }

    @Test
    void shouldThrowInvalidFieldValueExceptionWhenSettingNegativePrice() {
        assertThrows(InvalidFieldValueException.class, () -> {
            Phone phone = new ClassicPhone("Samsung", "S21", -100, 2021, 128);
        });
    }

    @Test
    void shouldThrowObjectNotFoundExceptionWhenUpdatingNonExistingObject() {
        Store store = new Store("Тест", "Тестова адреса");
        Phone existing = new ClassicPhone("Samsung", "S21", 25000, 2021, 128);
        Phone updated = new ClassicPhone("Samsung", "S22", 30000, 2022, 256);

        assertThrows(ObjectNotFoundException.class, () -> {
            store.update(existing, updated);
        });
    }
}