import org.example.BonusService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BonusServiceTest {

    @Test
    public void testRegisteredUnderLimit() {
        BonusService service = new BonusService();

        // подготавливаем данные:
        long amount1 = 1_000;
        boolean isRegistered1 = true;
        int expected1 = 30;
        //System.out.println("1. " + expected1 + " == ? == " + actual1);

        // вызываем целевой метод:
        int actual1 = service.calcBonus(amount1, isRegistered1);

        // производим проверку (сравниваем ожидаемый и фактический):
        Assertions.assertEquals(expected1, actual1);
    }

    @Test
    public void testUnregisteredUnderLimit() {
        BonusService service = new BonusService();
        // подготавливаем данные:
        long amount2 = 1_000_000;
        boolean isRegistered2 = false;
        int expected2 = 500;
        //System.out.println("2. " + expected2 + " == ? == " + actual2);

        // вызываем целевой метод:
        int actual2 = service.calcBonus(amount2, isRegistered2);

        // производим проверку (сравниваем ожидаемый и фактический):
        Assertions.assertEquals(expected2, actual2);
    }

    @Test
    public void calcBonusForRegisteredUserLimit() {
        BonusService service = new BonusService();
        int bonus = service.calcBonus(10_000, true);
        Assertions.assertEquals(300, bonus, "Бонус для зарегистрированногопользователя(10_000)");
    }

    @Test
    public void calcBonusForRegisteredUserOverLimit() {
        BonusService service = new BonusService();
        int bonus = service.calcBonus(20_000, true);
        Assertions.assertEquals(500, bonus, "Бонус ограничен 500 для зарегистрированного пользователя (20_000)");
    }

    @Test
    public void calcBonusForUnderRegisteredUserUnderLimit() {
        BonusService service = new BonusService();
        int bonus = service.calcBonus(50_000, false);
        Assertions.assertEquals(500, bonus, "Бонус ограничен 500 для незарегистрированного пользователя (50_000)");
    }
}

