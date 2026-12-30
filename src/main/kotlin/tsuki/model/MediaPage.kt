package tsuki.model

/**
 * A single page (image) of an episode, kept for compatibility with
 * reader/bookmark features in downstream apps.
 */
public data class MediaPage(
	@JvmField public val id: Long,
	@JvmField public val url: String,
	@JvmField public val preview: String?,
	@JvmField public val source: MediaSource,
	/**
	 * Subtitle tracks offered for this video page.
	 */
	@JvmField public val subtitles: List<SubtitleTrack> = emptyList(),
)
