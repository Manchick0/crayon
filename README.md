![Crayon](./banner.png)

# Crayon 🖍

Crayon is a tiny library for working with SGR (Set Graphic Rendition) escape sequences in Java. It provides
an intuitive chainable API for building up a `Style`, which can then be applied to a `CharSequence` to build a final result:

```java
void main(String[] args) {
    IO.println(Crayon.brightYellow().bold("Hello, Marie!"));
}
```

To include Crayon in your project, depend on it in your `build.gradle`/`pom.xml`.

```kts
dependencies {
    implementation("com.manchickas:crayon:1.0.0")
}
```

```xml
<dependency>
    <groupId>com.manchickas</groupId>
    <artifactId>Crayon</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Usage

The core of Crayon is the `Style` class, which is used to describe a specific SGR sequence programatically. It can be
built in a builder-like manner, and then applied to a `CharSequence` to produce a final result.

To start composing a `Style`, use the `Crayon` entrypoint:

```java
Style style = Crayon.brightRed()
        .underline()
        .bold();
```

Composing a `Style` creates a new `Style` instance, keeping the original one untouched. That means you can easily
reuse existing `Style` instances multiple times, if needed.

To apply a `Style` to a `String`, use the `apply(String)` method, which wraps the provided `String` in the appropriate
SGR escape sequences:

```java
String result = style.apply("Caution!"); // \ESC[91m\ESC[4m\ESC[1mCaution!\ESC[39m\ESC[24m\ESC[22m
```

Since it's much more common for a `Style` to only ever be used once, Crayon provides
overloads for all of its composition methods that accept a `CharSequence` directly. These
let you save yourself an `apply()` call:

```java
String result = Crayon.underline()
        .color(0x708090)
        .bold("How convenient!"); // \ESC[4m\ESC[38;2;112;128;144\ESC[1How convenient!\ESC[24m\ESC[39m\ESC[22m
```

### Nested Styling

Crayon achieves nested styling through a notion of an _escaped_ `Style`. An escaped `Style` applies
the escape sequences of its operand backwards, leading to the desired result.

To escape a `Style`, use `Style.escape()`. Alternatively, one of the `wrap` method overloads
may be used to procude a nested-styled `CharSequence` directly:

```java
String result = Crayon.gray().wrap(esc -> String.format("Hello, %s!", esc.pink("Marie")));
```

## Disabling Crayon

By default, Crayon attempts to detect whether it's running in a terminal and decide on its state accordingly.
You may, however, wish to override this behavior manually. Crayon is controlled through the `-DCrayon`
JVM flag.

| Flag       | Aliases                   | State                                                                                                           |
|------------|---------------------------|-----------------------------------------------------------------------------------------------------------------|
| `disabled` | `disable`, `false`, `off` | Crayon is globally disabled. Style application becomes a no-op.                                                 |
| `enabled`  | `enable`, `true`, `on`    | Crayon is globally enabled. Style application always occurs.                                                    |
| `color`    | `colors`, `sgr`           | Crayon is only enabled for SGR sequences. More advanced style applications, such as hyperlinks, become a no-op. |
| `default`  | `auto`                    | The default. The state of Crayon is determined by the state of the terminal.                                    |
