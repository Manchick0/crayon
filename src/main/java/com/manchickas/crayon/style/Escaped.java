package com.manchickas.crayon.style;

import com.manchickas.crayon.Style;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public final class Escaped extends Style {

    private final @NotNull Style operand;

    public Escaped(@NotNull Style operand) {
        super(null);
        this.operand = Objects.requireNonNull(operand);
    }

    @Override
    public @NotNull StringBuilder begin(@NotNull StringBuilder buffer) {
        return this.operand.end(buffer);
    }

    @Override
    public @NotNull StringBuilder end(@NotNull StringBuilder buffer) {
        return this.operand.begin(buffer);
    }
}
