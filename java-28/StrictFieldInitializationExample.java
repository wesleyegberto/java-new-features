/**
 * To see the problem where the type default value can be read:
 * - `java StrictFieldInitializationExample.java`
 *
 * To see the fixed behavior:
 * - `java --source 28 --enable-preview StrictFieldInitializationExample.java`
 *
 * To see the flag:
 * - `javac --source 28 --enable-preview StrictFieldInitializationExample.java`
 * - `javap StrictFieldInitializationExample.class`
 */
public class StrictFieldInitializationExample {
	public static final long appID = Log.currentPID();

	public static void main() {
		IO.println("App[" + appID + "] has started");
		Log.log("Completed 'main'");
	}

}

class Log {
	private static final String prefix = "App[" + StrictFieldInitializationExample.appID + "]: ";

	public static void log(String msg) {
		IO.println(prefix + msg);
	}

	public static long currentPID() {
		return ProcessHandle.current().pid();
	}
}
