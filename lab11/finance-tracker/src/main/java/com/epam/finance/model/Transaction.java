package com.epam.finance.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import com.epam.finance.exception.ValidationException;
import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.TransactionType;

public abstract class Transaction implements Validatable, CsvSerializable {

    public static final int MAX_DESCRIPTION_LENGTH = 100;
    public static final int MAX_FRACTION_DIGITS = 2;
    public static final BigDecimal MAX_AMOUNT = new BigDecimal("1000000000");

    private final long id;
    private LocalDate date;
    private BigDecimal amount;
    private Category category;
    private String description;

    protected Transaction(long id, LocalDate date, BigDecimal amount, Category category, String description) {
        this.id = id;
        this.date = date;
        this.amount = amount;
        this.category = category;
        this.description = normalize(description);
    }

    protected static String normalize(String text) {
        return text == null ? "" : text.replaceAll("[\\r\\n]+", " ").trim();
    }

    public long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = normalize(description);
    }

    public abstract TransactionType getType();

    public abstract BigDecimal getSignedAmount();

    public abstract String getDetails();

    public abstract String getExtraValue();

    protected void validateDetails() {
        // по умолчанию дополнительных полей нет
    }

    @Override
    public void validate() {
        if (date == null) {
            throw new ValidationException("Дата не указана");
        }
        if (amount == null) {
            throw new ValidationException("Сумма не указана");
        }
        if (amount.signum() <= 0) {
            throw new ValidationException("Сумма должна быть больше нуля");
        }
        if (amount.stripTrailingZeros().scale() > MAX_FRACTION_DIGITS) {
            throw new ValidationException("Сумма может содержать не более двух знаков после запятой");
        }
        if (amount.compareTo(MAX_AMOUNT) > 0) {
            throw new ValidationException("Сумма не может превышать 1 000 000 000");
        }
        if (category == null) {
            throw new ValidationException("Категория не выбрана");
        }
        if (category.getType() != getType()) {
            throw new ValidationException("Категория «" + category + "» не подходит для операции типа «"
                    + getType() + "»");
        }
        if (description.length() > MAX_DESCRIPTION_LENGTH) {
            throw new ValidationException("Описание не должно быть длиннее " + MAX_DESCRIPTION_LENGTH + " символов");
        }
        validateDetails();
    }

    @Override
    public List<String> toCsvFields() {
        return Arrays.asList(getType().name(), String.valueOf(id), date.toString(), amount.toPlainString(),
                category.name(), description, getExtraValue());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        return id == ((Transaction) o).id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id=" + id + ", date=" + date + ", amount=" + amount
                + ", category=" + (category == null ? null : category.name())
                + ", description='" + description + "', details='" + getDetails() + "'}";
    }
}
