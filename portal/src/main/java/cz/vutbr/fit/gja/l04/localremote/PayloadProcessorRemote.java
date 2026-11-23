package cz.vutbr.fit.gja.l04.localremote;

import jakarta.ejb.Remote;

/**
 * Remote business interface: designed for cross-JVM calls and passes arguments
 * <b>by value</b> (serialization + deserialization), even if caller and callee
 * reside in the same server.
 */
@Remote
public interface PayloadProcessorRemote extends PayloadProcessor {
}