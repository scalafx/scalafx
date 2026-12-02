ScalaFX Incubator provides ScalaFX wrappers for JavaFX incubator modules. It is available for Scala 3 only.

JavaFX incubator modules contain features that are not yet final.
Their API may change, or be removed, in future JavaFX releases.
Consequently, the API of ScalaFX Incubator may change in future releases too.

## Package Structure

ScalaFX Incubator package structure corresponds to JavaFX incubator package structure,
for instance [[scalafx.incubator.scene.control.richtext]] corresponds to `jfx.incubator.scene.control.richtext`.

## Usage

Implicit conversions from JavaFX incubator classes to ScalaFX are defined in companion objects of the ScalaFX
classes, they are found without an import when the expected type is a ScalaFX class, for instance
`val pos: TextPos = jfxTextArea.getCaretPosition`. Calling a ScalaFX member directly on a JavaFX object needs
the conversions imported, `import scalafx.incubator.scene.control.richtext.RichTextIncludes.*`.
[[scalafx.incubator.scene.control.richtext.RichTextIncludes RichTextIncludes]] is not included in `scalafx.Includes`.
