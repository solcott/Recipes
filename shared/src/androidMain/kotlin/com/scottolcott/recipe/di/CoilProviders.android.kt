package com.scottolcott.recipe.di

import android.net.http.HttpEngine
import coil3.PlatformContext
import coil3.annotation.ExperimentalCoilApi
import coil3.network.NetworkClient
import coil3.network.httpengine.asNetworkClient
import coil3.network.httpengine.isHttpEngineAvailable
import coil3.network.ktor3.asNetworkClient
import coil3.util.CoilUtils
import io.ktor.client.HttpClient

@OptIn(ExperimentalCoilApi::class)
actual fun newNetworkClient(
  platformContext: PlatformContext,
  httpClient: Lazy<HttpClient>,
): NetworkClient =
  if (CoilUtils.isHttpEngineAvailable()) {
    HttpEngine.Builder(platformContext).build().asNetworkClient()
  } else {
    httpClient.value.asNetworkClient()
  }
