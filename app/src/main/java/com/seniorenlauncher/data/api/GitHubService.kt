package com.seniorenlauncher.data.api

import retrofit2.http.GET

interface GitHubService {
    @GET("repos/$REPO/releases/latest")
    suspend fun getLatestRelease(): GitHubRelease

    companion object {
        /** Where this app's releases are published. Our fork: builds signed with our own key (see FORK.md). */
        const val REPO = "jhofstede/senioren-launcher-ru"
    }
}
