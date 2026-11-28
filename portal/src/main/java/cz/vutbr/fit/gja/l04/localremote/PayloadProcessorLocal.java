package cz.vutbr.fit.gja.l04.localremote;

import jakarta.ejb.Local;

/**
 * Local business interface: invocations stay inside the same JVM and pass
 * arguments <b>by reference</b> (no serialization).
 */
@Local
public interface PayloadProcessorLocal extends PayloadProcessor {
}