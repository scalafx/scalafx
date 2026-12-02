# ScalaFX Incubator

ScalaFX Incubator provides ScalaFX wrappers for JavaFX incubator modules. Currently, it supports
[RichTextArea](https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/RichTextArea.html)
and [CodeArea](https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/CodeArea.html)
from the JavaFX module `jfx.incubator.richtext`:

* `RichTextArea` - a control for visualizing and editing rich text that can be styled in a variety of ways.
* `CodeArea` - an editable text component supporting styling of plain text, for instance, syntax highlighting.

| [RichTextAreaDemo](../scalafx-incubator-demos/src/main/scala/scalafx/incubator/richtext/RichTextAreaDemo.scala) | [CodeAreaDemo](../scalafx-incubator-demos/src/main/scala/scalafx/incubator/richtext/CodeAreaDemo.scala) | [SimpleViewOnlyStyledModelDemo](../scalafx-incubator-demos/src/main/scala/scalafx/incubator/richtext/SimpleViewOnlyStyledModelDemo.scala) |
|:---:|:---:|:---:|
| <img src="../docs/images/RichTextArea_Demo.png" alt="RichTextArea demo: a rich text editor with a formatting toolbar and styled text" width="280"> | <img src="../docs/images/CodeArea_Demo.png" alt="CodeArea demo: Scala source code with syntax highlighting and line numbers" width="280"> | <img src="../docs/images/SimpleViewOnlyStyledModel_Demo.png" alt="SimpleViewOnlyStyledModel demo: a read-only document with headings, highlights, bullets, a tab-stop table, and an embedded button" width="280"> |

**Note:** JavaFX incubator features are not final. Their API may change, or be removed, in future JavaFX releases.
Consequently, the API of ScalaFX Incubator may change in future releases too.

ScalaFX Incubator is published as a separate artifact, `scalafx-incubator`, so the core `scalafx` artifact does not
depend on JavaFX incubator modules. It is available for Scala 3 only.
API documentation: [ScalaFX Incubator Scaladoc](https://javadoc.io/doc/org.scalafx/scalafx-incubator_3).

## What is wrapped

Package `scalafx.incubator.scene.control.richtext`:

* `RichTextArea`, `CodeArea`
* `TextPos`, `SelectionSegment`, `Marker`, `LineEnding`
* `SideDecorator`, `LineNumberDecorator`, `SyntaxDecorator`

Package `scalafx.incubator.scene.control.richtext.model`:

* `StyleAttributeMap` (with standard attributes like `StyleAttributeMap.Bold`), `StyleAttribute`
  * standard attributes have Scala value types, for instance, `StyleAttributeMap.Bold` is `StyleAttribute[Boolean]`
    and `StyleAttributeMap.TextColor` is `StyleAttribute[Color]` (ScalaFX `Color`), values are converted to and from
    JavaFX: `attrs.get(StyleAttributeMap.FontSize)` returns `Option[Double]`
* `RichParagraph`, `StyledSegment`, `StyledInput`, `ContentChange`, `ParagraphDirection`, `TabStops`, `EmbeddedImage`
* models: `StyledTextModel`, `RichTextModel`, `BasicTextModel`, `CodeTextModel`, `SimpleViewOnlyStyledModel`

Advanced API, like input maps and key bindings, data format handlers, style handler registry, and skins, is not wrapped
yet. It can be used directly through the JavaFX API, for instance, `RichTextArea.inputMap` returns the JavaFX
`InputMap`.

### Implicit conversions

Implicit conversions from JavaFX incubator classes to ScalaFX are defined in companion objects of the ScalaFX
classes, they are found without an import when the expected type is a ScalaFX class, for instance
`val pos: TextPos = jfxTextArea.getCaretPosition`. Calling a ScalaFX member directly on a JavaFX object needs
the conversions imported, `import scalafx.incubator.scene.control.richtext.RichTextIncludes.*`.
`RichTextIncludes` is not included in `scalafx.Includes`.

## Example SBT project

ScalaFX Incubator 27 requires Java 25 or newer (a JavaFX 27 requirement) and Scala 3.3 LTS or newer.
The `scalafx-incubator` dependency brings in `scalafx` and the JavaFX modules, including the JavaFX incubator modules,
there is no need to add them explicitly.

Project layout:

```
project/build.properties
build.sbt
src/main/scala/hello/RichTextHello.scala
```

`project/build.properties`:

```
sbt.version=2.1.2
```

`build.sbt`:

```scala
name         := "scalafx-incubator-hello"
scalaVersion := "3.3.9"

libraryDependencies += "org.scalafx" %% "scalafx-incubator" % "27.0.0-R40"

// Run the application in a separate JVM
fork := true
```

`src/main/scala/hello/RichTextHello.scala`:

```scala
package hello

import scalafx.application.JFXApp3
import scalafx.application.JFXApp3.PrimaryStage
import scalafx.geometry.Insets
import scalafx.incubator.scene.control.richtext.model.StyleAttributeMap
import scalafx.incubator.scene.control.richtext.{RichTextArea, SelectionSegment}
import scalafx.scene.Scene
import scalafx.scene.control.{Button, ToolBar}
import scalafx.scene.layout.BorderPane
import scalafx.scene.paint.Color

object RichTextHello extends JFXApp3 {

  override def start(): Unit = {

    val textArea = new RichTextArea {
      wrapText = true
      contentPadding = Insets(10)
    }

    // Add some styled text
    val heading = StyleAttributeMap.builder().setBold(true).setFontSize(20).setTextColor(Color.DarkBlue).build()
    textArea.appendText("Hello RichTextArea!\n", heading)
    textArea.appendText("Select some text and make it ")
    textArea.appendText("bold", StyleAttributeMap.of(StyleAttributeMap.Bold, true))
    textArea.appendText(" or ")
    textArea.appendText("red", StyleAttributeMap.of(StyleAttributeMap.TextColor, Color.Red))
    textArea.appendText(".")

    // Apply style attributes to the selected text
    def styleSelection(attrs: StyleAttributeMap): Unit = {
      val selection: SelectionSegment = textArea.selection()
      if (selection != null) textArea.applyStyle(selection.min, selection.max, attrs)
    }

    stage = new PrimaryStage {
      title = "ScalaFX Incubator - RichTextArea"
      scene = new Scene(500, 300) {
        root = new BorderPane {
          top = new ToolBar {
            items = Seq(
              new Button("Bold") {
                focusTraversable = false
                onAction = _ => styleSelection(StyleAttributeMap.of(StyleAttributeMap.Bold, true))
              },
              new Button("Red") {
                focusTraversable = false
                onAction = _ => styleSelection(StyleAttributeMap.of(StyleAttributeMap.TextColor, Color.Red))
              }
            )
          }
          center = textArea
        }
      }
    }
  }
}
```

Run the application with:

```
sbt run
```

When running, JavaFX prints warnings like `WARNING: Using incubating API from an unnamed module: ...`.
This is expected, it indicates that an incubator module is being used.

## Development snapshots

Snapshot builds, for instance, `27.0.0-R40-SNAPSHOT`, are published to the
[Maven Central snapshots repository](https://central.sonatype.com/repository/maven-snapshots/org/scalafx/).
To try one, add the snapshots resolver and use the snapshot version in `build.sbt`:

```scala
resolvers += Resolver.sonatypeCentralSnapshots

libraryDependencies += "org.scalafx" %% "scalafx-incubator" % "27.0.0-R40-SNAPSHOT"
```

For other build tools, add `https://central.sonatype.com/repository/maven-snapshots/` as a Maven repository.
Snapshots change without notice, use them only for testing.

## More examples

More complete examples are in the [scalafx-incubator-demos](../scalafx-incubator-demos) project, package `scalafx.incubator.richtext`:

* [RichTextAreaDemo](../scalafx-incubator-demos/src/main/scala/scalafx/incubator/richtext/RichTextAreaDemo.scala) -
  a simple rich text editor: character and paragraph styles, undo/redo, line numbers, caret position tracking.
* [CodeAreaDemo](../scalafx-incubator-demos/src/main/scala/scalafx/incubator/richtext/CodeAreaDemo.scala) -
  a code editor with Scala syntax highlighting implemented with a `SyntaxDecorator`.
* [SimpleViewOnlyStyledModelDemo](../scalafx-incubator-demos/src/main/scala/scalafx/incubator/richtext/SimpleViewOnlyStyledModelDemo.scala) -
  a read-only document with highlights, wavy underlines, bullets, tab stops, and embedded nodes.

To run the demos, clone the [ScalaFX repository](https://github.com/scalafx/scalafx) and, in its root directory, run:

```
sbt scalafxIncubatorDemos/run
```

sbt lists the demos and asks which one to run. To run a specific demo directly:

```
sbt "scalafxIncubatorDemos/runMain scalafx.incubator.richtext.CodeAreaDemo"
```
