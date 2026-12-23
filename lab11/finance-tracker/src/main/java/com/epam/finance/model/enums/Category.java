package com.epam.finance.model.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum Category {
    SALARY("Зарплата", TransactionType.INCOME),
    FREELANCE("Подработка", TransactionType.INCOME),
    OTHER_INCOME("Прочие доходы", TransactionType.INCOME),
    FOOD("Еда", TransactionType.EXPENSE),
    TRANSPORT("Транспорт", TransactionType.EXPENSE),
    HOUSING("Жильё", TransactionType.EXPENSE),
    ENTERTAINMENT("Развлечения", TransactionType.EXPENSE),
    HEALTH("Здоровье", TransactionType.EXPENSE),
    OTHER_EXPENSE("Прочие расходы", TransactionType.EXPENSE);

    private final String displayName;
    private final TransactionType type;

    Category(String displayName, TransactionType type) {
        this.displayName = displayName;
        this.type = type;
    }

    public String getDisplayName() {
        return displayName;
    }

    public TransactionType getType() {
        return type;
    }

    public static List<Category> forType(TransactionType type) {
        return Arrays.stream(values())
                .filter(category -> category.type == type)
                .collect(Collectors.toList());
    }

    @Override
    public String toString() {
        return displayName;
    }
}
