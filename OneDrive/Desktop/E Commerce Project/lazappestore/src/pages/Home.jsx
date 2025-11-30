import React from 'react'
import Hero from '../components/Hero'
import ProductCard from '../components/ProductCard'
import products from '../data/products'
import { useState } from 'react'
import Footer from '../components/Footer'
import SubscribeSection from '../components/SubscribeSection'
import FeaturedProducts from '../components/FeaturedProducts'

function Home() {
  const [selectedCategory, setSelectedCategory] = useState('All')
  const categories = ['All', ...Array.from(new Set(products.map(p => p.category)))]

  return (
    <div>
      {/* Removed development-only banner */}
      <Hero />
      {/* category selector removed per design request */}
      {/* Slider area intentionally removed here; featured products will appear further down as the 'Popular/Featured' section */}

      {/* Category Selector */}
      <section className="container mx-auto px-6 py-4">
        <div className="flex items-center gap-3 overflow-x-auto py-2">
          {categories.map(c => (
            <button key={c} onClick={() => setSelectedCategory(c)} className={`px-4 py-2 rounded-full ${selectedCategory === c ? 'bg-store-50 border border-store-500 text-store-600' : 'bg-white border border-gray-100'}`}>
              {c}
            </button>
          ))}
        </div>
      </section>

      {/* Product Grid Section */}
      <section className="container mx-auto px-6 py-8">
        <h2 className="text-xl font-semibold mb-4 text-gray-900 inline-block border-b-4 border-store-500 pb-1">All products</h2>
        <div className="grid grid-cols-2 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-4 gap-6">
          {products.filter(p => selectedCategory === 'All' || p.category === selectedCategory).slice(0,12).map(p => <ProductCard key={p.id} product={p} />)}
        </div>
      </section>

      {/* Popular products grid replaced with featured carousel as per video */}
      <FeaturedProducts visible={3} />
      <SubscribeSection />
      <Footer />
    </div>
  )
}

export default Home;
