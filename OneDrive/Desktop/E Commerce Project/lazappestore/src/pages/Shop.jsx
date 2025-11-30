import React, { useMemo, useState } from 'react'
import ProductCard from '../components/ProductCard'
import products from '../data/products'
import Footer from '../components/Footer'
import PageBanner from '../components/PageBanner'
import FeaturedProducts from '../components/FeaturedProducts'

const Shop = () => {
  const [selectedCategory, setSelectedCategory] = useState('All')
  const [minPrice, setMinPrice] = useState(0)
  const [maxPrice, setMaxPrice] = useState(100000)
  const [minimumRating, setMinimumRating] = useState(0)
  const [sortBy, setSortBy] = useState('popular')
  const categories = ['All', ...Array.from(new Set(products.map(p => p.category)))]
  // filter by category, price, and rating
  const filtered = useMemo(() => {
    return products.filter(p => {
      const inCategory = selectedCategory === 'All' || p.category === selectedCategory
      const price = Number(String(p.offerPrice || p.price).replace(/[^0-9.-]+/g, ''))
      const inPrice = price >= minPrice && price <= maxPrice
      const inRating = p.rating >= minimumRating
      return inCategory && inPrice && inRating
    })
  }, [selectedCategory, minPrice, maxPrice, minimumRating])

  const visible = useMemo(() => {
    let items = filtered
    if(sortBy === 'price-asc') items = items.slice().sort((a,b) => Number(String(a.offerPrice || a.price).replace(/[^0-9.-]+/g, '')) - Number(String(b.offerPrice || b.price).replace(/[^0-9.-]+/g, '')))
    else if(sortBy === 'price-desc') items = items.slice().sort((a,b) => Number(String(b.offerPrice || b.price).replace(/[^0-9.-]+/g, '')) - Number(String(a.offerPrice || a.price).replace(/[^0-9.-]+/g, '')))
    else if(sortBy === 'rating') items = items.slice().sort((a,b) => b.rating - a.rating)
    else items = items.slice() // popular – default order
    return items.slice(0, 12)
  }, [filtered, sortBy])
  return (
    <div>
      <PageBanner title="Shop" subtitle="Browse curated collections and top deals" ctaText="Shop all" ctaLink="/shop" imageSrc={products[0].image} />
      <div className="container mx-auto px-6 py-8">
        <div className="grid grid-cols-1 lg:grid-cols-12 gap-6">
          {/* Sidebar filters */}
          <aside className="lg:col-span-3 bg-white rounded-lg p-4 shadow-sm">
            <h3 className="font-semibold text-lg mb-3">Filters</h3>
            <div className="mb-3">
              <label className="block text-sm font-medium text-gray-700 mb-2">Category</label>
              <div className="flex flex-col gap-2">
                {categories.map(c => (
                  <button key={c} onClick={() => setSelectedCategory(c)} className={`text-left px-3 py-2 rounded ${selectedCategory === c ? 'bg-store-50 border border-store-500 text-store-600' : 'bg-white border border-gray-100 hover:bg-gray-50'}`}>{c}</button>
                ))}
              </div>
            </div>
            <div className="mb-3">
              <label className="block text-sm font-medium text-gray-700 mb-2">Price</label>
              <div className="flex items-center gap-2">
                <input type="number" min={0} value={minPrice} onChange={e => setMinPrice(Number(e.target.value))} className="w-full border rounded px-2 py-1" placeholder="Min" />
                <input type="number" min={0} value={maxPrice} onChange={e => setMaxPrice(Number(e.target.value))} className="w-full border rounded px-2 py-1" placeholder="Max" />
              </div>
            </div>
            <div className="mb-3">
              <label className="block text-sm font-medium text-gray-700 mb-2">Min Rating</label>
              <div className="flex items-center gap-2">
                {[0,1,2,3,4].map(r => (
                  <button key={r} onClick={() => setMinimumRating(r)} className={`px-3 py-2 rounded ${minimumRating === r ? 'bg-store-50 border border-store-500 text-store-600' : 'bg-white border border-gray-100 hover:bg-gray-50'}`}>{r}+</button>
                ))}
              </div>
            </div>
            <div className="mb-3">
              <label className="block text-sm font-medium text-gray-700 mb-2">Sort by</label>
              <select value={sortBy} onChange={e => setSortBy(e.target.value)} className="border rounded w-full px-3 py-2">
                <option value="popular">Popular</option>
                <option value="rating">Top Rated</option>
                <option value="price-asc">Price: Low to High</option>
                <option value="price-desc">Price: High to Low</option>
              </select>
            </div>
          </aside>
          {/* Product Grid */}
          <main className="lg:col-span-9">
            <div className="flex items-center justify-between mb-6">
              <h1 className="text-3xl font-bold">Shop</h1>
              <div className="flex items-center gap-3">
                <div className="hidden sm:block text-sm text-gray-600">Showing {visible.length} results</div>
                {/* Keep category selector for compact view */}
                <div className="sm:hidden">
                  <select value={selectedCategory} onChange={e => setSelectedCategory(e.target.value)} className="border rounded px-3 py-2">
                    {categories.map(c => <option key={c} value={c}>{c}</option>)}
                  </select>
                </div>
              </div>
            </div>
            <div className="grid grid-cols-2 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-3 xl:grid-cols-4 gap-6">
              {visible.map((p) => (
                <ProductCard key={p.id} product={p} />
              ))}
            </div>
          </main>
        </div>
      </div>
      <FeaturedProducts visible={3} />
      <Footer />
    </div>
  )
}

export default Shop
