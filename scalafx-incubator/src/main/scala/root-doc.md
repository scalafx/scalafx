ScalaFX Incubator provides ScalaFX wrappers for JavaFX incubator modules. It is available for Scala 3 only.

JavaFX incubator modules contain features that are not yet final.
Their API may change, or be removed, in future JavaFX releases.
Consequently, the API of ScalaFX Incubator may change in future releases too.

## Package Structure

ScalaFX Incubator package structure corresponds to JavaFX incubator package structure,
for instance [[scalafx.incubator.scene.control.richtext]] corresponds to `jfx.incubator.scene.control.richtext`.

## Usage

ScalaFX Incubator is not included in `scalafx.Includes`, its implicit conversions need to be imported explicitly:

```scala
import scalafx.Includes.*
import scalafx.incubator.scene.control.richtext.RichTextIncludes.*
```
