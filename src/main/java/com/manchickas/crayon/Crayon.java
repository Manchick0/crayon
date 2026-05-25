package com.manchickas.crayon;

import com.manchickas.crayon.style.Empty;
import com.manchickas.crayon.style.SGR;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.net.URI;
import java.util.Objects;

public final class Crayon {

    private static final @NotNull State STATE = Crayon.readState();
    private static final boolean TERMINAL     = Crayon.hasTerminal();

    private static final Style BOLD           = SGR.BOLD.apply(null);
    private static final Style DIM            = SGR.DIM.apply(null);
    private static final Style ITALIC         = SGR.ITALIC.apply(null);
    private static final Style UNDERLINE      = SGR.UNDERLINE.apply(null);
    private static final Style STRIKETHROUGH  = SGR.STRIKETHROUGH.apply(null);
    private static final Style BLACK          = SGR.BLACK.apply(null);
    private static final Style RED            = SGR.RED.apply(null);
    private static final Style GREEN          = SGR.GREEN.apply(null);
    private static final Style YELLOW         = SGR.YELLOW.apply(null);
    private static final Style BLUE           = SGR.BLUE.apply(null);
    private static final Style MAGENTA        = SGR.MAGENTA.apply(null);
    private static final Style CYAN           = SGR.CYAN.apply(null);
    private static final Style WHITE          = SGR.WHITE.apply(null);
    private static final Style BLACK_BRIGHT   = SGR.BLACK_BRIGHT.apply(null);
    private static final Style RED_BRIGHT     = SGR.RED_BRIGHT.apply(null);
    private static final Style GREEN_BRIGHT   = SGR.GREEN_BRIGHT.apply(null);
    private static final Style YELLOW_BRIGHT  = SGR.YELLOW_BRIGHT.apply(null);
    private static final Style BLUE_BRIGHT    = SGR.BLUE_BRIGHT.apply(null);
    private static final Style MAGENTA_BRIGHT = SGR.MAGENTA_BRIGHT.apply(null);
    private static final Style CYAN_BRIGHT    = SGR.CYAN_BRIGHT.apply(null);
    private static final Style WHITE_BRIGHT   = SGR.WHITE_BRIGHT.apply(null);

    private Crayon() {
        throw new UnsupportedOperationException();
    }

    public static @NotNull Style empty() {
        return new Empty(null);
    }

    public static @NotNull Style bold() {
        return Crayon.BOLD;
    }

    public static @NotNull String bold(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.BOLD.wrap(sqc);
    }

    public static @NotNull String bold(char c) {
        return Crayon.BOLD.wrap(c);
    }

    public static @NotNull Style dim() {
        return Crayon.DIM;
    }

    public static @NotNull String dim(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.DIM.wrap(sqc);
    }

    public static @NotNull String dim(char c) {
        return Crayon.DIM.wrap(c);
    }

    public static @NotNull Style italic() {
        return Crayon.ITALIC;
    }

    public static @NotNull String italic(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.ITALIC.wrap(sqc);
    }

    public static @NotNull String italic(char c) {
        return Crayon.ITALIC.wrap(c);
    }

    public static @NotNull Style underline() {
        return Crayon.UNDERLINE;
    }

    public static @NotNull String underline(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.UNDERLINE.wrap(sqc);
    }

    public static @NotNull String underline(char c) {
        return Crayon.UNDERLINE.wrap(c);
    }

    public static @NotNull Style strikethrough() {
        return Crayon.STRIKETHROUGH;
    }

    public static @NotNull String strikethrough(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.STRIKETHROUGH.wrap(sqc);
    }

    public static @NotNull String strikethrough(char c) {
        return Crayon.STRIKETHROUGH.wrap(c);
    }

    public static @NotNull Style black() {
        return Crayon.BLACK;
    }

    public static @NotNull String black(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.BLACK.wrap(sqc);
    }

    public static @NotNull String black(char c) {
        return Crayon.BLACK.wrap(c);
    }

    public static @NotNull Style red() {
        return Crayon.RED;
    }

    public static @NotNull String red(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.RED.wrap(sqc);
    }

    public static @NotNull String red(char c) {
        return Crayon.RED.wrap(c);
    }

    public static @NotNull Style green() {
        return Crayon.GREEN;
    }

    public static @NotNull String green(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.GREEN.wrap(sqc);
    }

    public static @NotNull String green(char c) {
        return Crayon.GREEN.wrap(c);
    }

    public static @NotNull Style yellow() {
        return Crayon.YELLOW;
    }

    public static @NotNull String yellow(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.YELLOW.wrap(sqc);
    }

    public static @NotNull String yellow(char c) {
        return Crayon.YELLOW.wrap(c);
    }

    public static @NotNull Style blue() {
        return Crayon.BLUE;
    }

    public static @NotNull String blue(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.BLUE.wrap(sqc);
    }

    public static @NotNull String blue(char c) {
        return Crayon.BLUE.wrap(c);
    }

    public static @NotNull Style purple() {
        return Crayon.MAGENTA;
    }

    public static @NotNull String purple(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.MAGENTA.wrap(sqc);
    }

    public static @NotNull String purple(char c) {
        return Crayon.MAGENTA.wrap(c);
    }

    public static @NotNull Style cyan() {
        return Crayon.CYAN;
    }

    public static @NotNull String cyan(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.CYAN.wrap(sqc);
    }

    public static @NotNull String cyan(char c) {
        return Crayon.CYAN.wrap(c);
    }

    public static @NotNull Style lightGray() {
        return Crayon.WHITE;
    }

    public static @NotNull String lightGray(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.WHITE.wrap(sqc);
    }

    public static @NotNull String lightGray(char c) {
        return Crayon.WHITE.wrap(c);
    }

    public static @NotNull Style gray() {
        return Crayon.BLACK_BRIGHT;
    }

    public static @NotNull String gray(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.BLACK_BRIGHT.wrap(sqc);
    }

    public static @NotNull String gray(char c) {
        return Crayon.BLACK_BRIGHT.wrap(c);
    }

    public static @NotNull Style brightRed() {
        return Crayon.RED_BRIGHT;
    }

    public static @NotNull String brightRed(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.RED_BRIGHT.wrap(sqc);
    }

    public static @NotNull String brightRed(char c) {
        return Crayon.RED_BRIGHT.wrap(c);
    }

    public static @NotNull Style brightGreen() {
        return Crayon.GREEN_BRIGHT;
    }

    public static @NotNull String brightGreen(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.GREEN_BRIGHT.wrap(sqc);
    }

    public static @NotNull String brightGreen(char c) {
        return Crayon.GREEN_BRIGHT.wrap(c);
    }

    public static @NotNull Style brightYellow() {
        return Crayon.YELLOW_BRIGHT;
    }

    public static @NotNull String brightYellow(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.YELLOW_BRIGHT.wrap(sqc);
    }

    public static @NotNull String brightYellow(char c) {
        return Crayon.YELLOW_BRIGHT.wrap(c);
    }

    public static @NotNull Style brightBlue() {
        return Crayon.BLUE_BRIGHT;
    }

    public static @NotNull String brightBlue(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.BLUE_BRIGHT.wrap(sqc);
    }

    public static @NotNull String brightBlue(char c) {
        return Crayon.BLUE_BRIGHT.wrap(c);
    }

    public static @NotNull Style pink() {
        return Crayon.MAGENTA_BRIGHT;
    }

    public static @NotNull String pink(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.MAGENTA_BRIGHT.wrap(sqc);
    }

    public static @NotNull String pink(char c) {
        return Crayon.MAGENTA_BRIGHT.wrap(c);
    }

    public static @NotNull Style brightCyan() {
        return Crayon.CYAN_BRIGHT;
    }

    public static @NotNull String brightCyan(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.CYAN_BRIGHT.wrap(sqc);
    }

    public static @NotNull String brightCyan(char c) {
        return Crayon.CYAN_BRIGHT.wrap(c);
    }

    public static @NotNull Style white() {
        return Crayon.WHITE_BRIGHT;
    }

    public static @NotNull String white(@NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return Crayon.WHITE_BRIGHT.wrap(sqc);
    }

    public static @NotNull String white(char c) {
        return Crayon.WHITE_BRIGHT.wrap(c);
    }

    public static @NotNull Style color(int color) {
        return SGR.FOREGROUND.apply(null, color);
    }

    public static @NotNull String color(int color, @NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return SGR.FOREGROUND.apply(null, color).wrap(sqc);
    }

    public static @NotNull String color(int color, char c) {
        return SGR.FOREGROUND.apply(null, color).wrap(c);
    }

    public static @NotNull Style background(int color) {
        return SGR.BACKGROUND.apply(null, color);
    }

    public static @NotNull String background(int color, @NotNull CharSequence sqc) {
        Objects.requireNonNull(sqc);
        return SGR.BACKGROUND.apply(null, color).wrap(sqc);
    }

    public static @NotNull String background(int color, char c) {
        return SGR.BACKGROUND.apply(null, color).wrap(c);
    }

    /// Determines whether `Crayon` is enabled.
    ///
    /// If the `color` flag is set to `true`, this method instead
    /// determines whether `Crayon` is enabled for **color** specifically,
    /// which has broader terminal support.
    ///
    /// The state of `Crayon` is determined when the class is first
    /// loaded by the `-Dcharcoal` system property:
    ///
    /// - If overridden to `"enabled"`, this method always returns `true`.
    /// - If overridden to `"disabled"`, this method always returns `false`.
    /// - If overridden to `"color"`, this method returns the provided `color` flag.
    ///
    /// Otherwise, the state of `Crayon` is determined heuristically based on
    /// whether the current environment feels like a terminal.
    ///
    /// @since `1.0.0`
    public static boolean isEnabled(boolean color) {
        return switch (Crayon.STATE) {
            case State.ENABLED  -> true;
            case State.DISABLED -> false;
            case State.COLOR    -> color;
            default             -> Crayon.TERMINAL;
        };
    }

    @ApiStatus.Internal
    private static boolean hasTerminal() {
        var terminal = System.console();
        if (terminal == null) {
            var env = System.getenv();
            return env.containsKey("TERM")
                    || env.containsKey("TERMINAL_EMULATOR")
                    || env.containsKey("TERM_PROGRAM")
                    || env.containsKey("COLORTERM");
        }
        return terminal.isTerminal(); // isatty
    }

    @ApiStatus.Internal
    private static @NotNull State readState() {
        var property = System.getProperty("crayon");
        if (property != null)
            return switch (property.trim()) {
                case "enabled",  "enable",  "true",  "on" -> State.ENABLED;
                case "disabled", "disable", "false", "off" -> State.DISABLED;
                case "color",    "colors",  "sgr" -> State.COLOR;
                case "default",  "auto" -> State.DEFAULT;
                default -> throw new IllegalStateException(String.format("Encountered an unrecognized state for '-Dcharcoal': '%s'", property));
            };
        return State.DEFAULT;
    }

    @ApiStatus.Internal
    private enum State {

        ENABLED,
        COLOR,
        DISABLED,
        DEFAULT
    }
}
