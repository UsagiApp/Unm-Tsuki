package tsuki.model

/**
 * A selectable video server/mirror for an episode, offered by a parser.
 *
 * [id] is opaque to the app and is passed back to
 * [tsuki.MediaParser.getVideoSources] or [tsuki.MediaParser.getPages]
 * when the user picks this server.
 */
public data class VideoServer(
	/**
	 * Stable parser-defined identifier of the server.
	 */
	@JvmField public val id: String,
	/**
	 * User-visible name of the server (e.g. "DU", "HDX").
	 */
	@JvmField public val name: String,
	/**
	 * Whether this server should be selected by default.
	 */
	@JvmField public val default: Boolean = false,
)
