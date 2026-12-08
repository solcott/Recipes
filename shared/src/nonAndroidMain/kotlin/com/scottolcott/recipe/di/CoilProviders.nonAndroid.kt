package com.scottolcott.recipe.di

import coil3.PlatformContext
import coil3.annotation.ExperimentalCoilApi
import coil3.network.NetworkClient
import coil3.network.ktor3.asNetworkClient
import io.ktor.client.HttpClient

@OptIn(ExperimentalCoilApi::class)
actual fun newNetworkClient(
  platformContext: PlatformContext,
  httpClient: Lazy<HttpClient>,
): NetworkClient = httpClient.value.asNetworkClient()
