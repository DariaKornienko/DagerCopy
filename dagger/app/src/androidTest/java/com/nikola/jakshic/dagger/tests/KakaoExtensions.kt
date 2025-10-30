import android.widget.TextView
import io.github.kakaocup.kakao.text.KTextView
import java.util.concurrent.atomic.AtomicReference

fun KTextView.getText(): String {
    val textRef = AtomicReference<String>()
    view.check { view, _ ->
        textRef.set((view as TextView).text.toString())
    }
    return textRef.get()
}
