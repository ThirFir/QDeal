package com.thirfir.core.network.di

import com.thirfir.core.network.scraper.AlgumonDealScraper
import com.thirfir.core.network.scraper.DealScraper
import com.thirfir.core.network.scraper.DealScraperFactory
import com.thirfir.core.network.scraper.DealScraperFactoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class ScraperModule {

    @Binds
    @Singleton
    abstract fun bindsDealScraperFactory(impl: DealScraperFactoryImpl): DealScraperFactory

    @Binds
    @Singleton
    abstract fun bindsAlgumonDealScraper(impl: AlgumonDealScraper): DealScraper
}