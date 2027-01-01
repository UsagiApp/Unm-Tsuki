package tsuki.model

public enum class ContentType {

	ANIME,

	MOVIE,

	TV_SERIES,

	/**
	 * Use this if the source provides mostly nsfw content.
	 */
	HENTAI,

	/**
	 * Adult live-action content.
	 */
	ADULT_MOVIE,

	/**
	 * Western animation
	 */
	OVA,

	SPECIAL,

	MUSIC_VIDEO,
	LIVE_ACTION,
	DOCUMENTARY,
	SHORT_FILM,
	GAME_CG,
	OTHER,
}
