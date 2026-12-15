package sk.pitowka.tamboui;

import dev.tamboui.backend.panama.PanamaBackend;
import dev.tamboui.style.Color;
import dev.tamboui.style.Style;
import dev.tamboui.terminal.Terminal;
import dev.tamboui.text.Text;
import dev.tamboui.widgets.paragraph.Paragraph;

public class SandBox {
    static void main() throws Exception {
        try (var backend = new PanamaBackend()) {
            backend.enableRawMode();
            backend.enterAlternateScreen();
            backend.hideCursor();

            var terminal = new Terminal<>(backend);

            while(true) {
                terminal.draw(frame -> {
                    var widget = Paragraph.builder()
                        .text(Text.from("Press 'q' to quit"))
                        .style(Style.EMPTY.fg(Color.CYAN))
                        .build();
                    frame.renderWidget(widget, frame.area());
                });

                int c = backend.read(100);   // čaká na kláves max. 100 ms
                if (c == 'q' || c == 'Q') {
                    break;
                }
            }
        }
    }
}
