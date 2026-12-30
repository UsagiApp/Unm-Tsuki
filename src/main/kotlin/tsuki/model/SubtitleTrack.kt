package tsuki.model

/**
 * A subtitle/caption track attached to a video source or page.
 */
public data class SubtitleTrack(
	/**
	 * Absolute URL of the subtitle file (e.g. .vtt, .srt, .ass).
	 */
	@JvmField public val url: String,
	/**
	 * Language code or language name as reported by the source (e.g. "vi", "en").
	 */
	@JvmField public val lang: String,
	/**
	 * User-visible label. When null or blank, [lang] should be shown instead.
	 */
	@JvmField public val label: String? = null,
	/**
	 * Whether the player should try to select this track by default.
	 */
	@JvmField public val default: Boolean = false,
) {

	/**
	 * Label to display in the player.
	 */
	public val displayName: String
		get() = label?.takeIf { it.isNotBlank() } ?: lang
}
