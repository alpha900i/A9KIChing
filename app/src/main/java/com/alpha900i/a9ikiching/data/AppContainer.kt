package com.alpha900i.a9ikiching.data

interface AppContainer {
    val repository: Repository
}

class DefaultAppContainer(
    private val dataSource: DataSource
): AppContainer {
    override val repository: Repository by lazy {
        ResourceRepository(dataSource = dataSource)
    }
}
