import React from 'react'
import { Link } from 'react-router-dom'
import { useAppContext } from '../context'
import { useNavigate } from 'react-router-dom'
import { useState } from 'react'

function ProductCard({ product }){
  const { addToCart, toggleWishlist, wishlist, buyNow } = useAppContext()
  const navigate = useNavigate()
  const [selectedSize, setSelectedSize] = useState(product.variants?.size?.[0] || '')
  const [selectedColor, setSelectedColor] = useState(product.variants?.color?.[0] || '')
  const shortDescription = product.description ? product.description.slice(0, 120) + (product.description.length > 120 ? '...' : '') : ''
  return (
    <div className="product-card bg-white rounded-xl p-4 border border-gray-100 shadow-sm hover:shadow-md transition-transform hover:-translate-y-1 flex flex-col items-stretch">
      <Link to={`/product/${product.id}`} className="block flex-1">
        <div className="product-img h-56 w-full flex items-center justify-center overflow-hidden mb-4 rounded-xl relative bg-gray-50">
          {/* discount badge (top-left) */}
          
          {product.offerPrice && (
            <div className="absolute left-2 top-2 bg-store-500 text-white px-2 py-1 text-xs rounded shadow">-{Math.round((1 - (parseFloat(product.offerPrice.replace(/[^0-9.]/g,'') || product.price.replace(/[^0-9.]/g,'')) / parseFloat(product.price.replace(/[^0-9.]/g,''))) * 100))}%</div>
          )}
          {/* wishlist heart overlay (top-right) */}
          <button onClick={(e)=>{ e.preventDefault(); toggleWishlist(product.id)}} className="absolute right-3 top-3 z-20 bg-white p-1 rounded-full shadow-sm border border-gray-100 w-8 h-8 flex items-center justify-center">
            <svg width="16" height="16" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg" className="inline" aria-hidden>
              <path fill={wishlist[product.id] ? 'red' : 'none'} stroke={wishlist[product.id] ? 'red' : 'currentColor'} strokeWidth="1.5" strokeLinecap="round" strokeLinejoin="round" d="M20.84 4.61a5.5 5.5 0 00-7.78 0L12 5.67l-1.06-1.06a5.5 5.5 0 10-7.78 7.78L12 21.23l8.84-8.84a5.5 5.5 0 000-7.78z"></path>
            </svg>
          </button>
          <img src={product.image} alt={product.title} className="max-h-full w-auto object-contain transition-transform duration-300 hover:scale-105"/>
        </div>
          <h3 className="text-base md:text-lg font-medium text-gray-900 mb-1">{product.title}</h3>
        <div className="text-sm text-gray-500 mb-1 leading-tight">{shortDescription}</div>
        <div className="flex items-center gap-2 text-sm text-gray-500 my-2">
          <span>{product.rating.toFixed(1)}</span>
          <div className="flex items-center gap-0.5">
            {Array.from({length:5}).map((_,i)=> (
              <svg key={i} className={`w-3 h-3 ${i < Math.floor(product.rating) ? 'text-yellow-400' : 'text-gray-300'}`} viewBox="0 0 20 20" fill="currentColor"><path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.286 3.946a1 1 0 00.95.69h4.148c.969 0 1.371 1.24.588 1.81l-3.36 2.438a1 1 0 00-.364 1.118l1.287 3.947c.3.922-.755 1.688-1.538 1.118l-3.36-2.438a1 1 0 00-1.175 0l-3.36 2.438c-.783.57-1.838-.196-1.538-1.118l1.287-3.947a1 1 0 00-.364-1.118L2.036 9.373c-.783-.57-.38-1.81.588-1.81h4.148a1 1 0 00.95-.69l1.286-3.946z"/></svg>
            ))}
          </div>
        </div>
        <div className="flex items-center gap-2 justify-center mb-2">
          {product.variants?.size && (
            <div className="text-xs text-gray-600">
              <label className="mr-1">Size:</label>
              <select value={selectedSize} onChange={e => setSelectedSize(e.target.value)} className="border rounded px-1 py-0.5">
                {product.variants.size.map(s => <option key={s} value={s}>{s}</option>)}
              </select>
            </div>
          )}
          {product.variants?.color && (
            <div className="text-xs text-gray-600">
              <label className="mr-1">Color:</label>
              <select value={selectedColor} onChange={e => setSelectedColor(e.target.value)} className="border rounded px-1 py-0.5">
                {product.variants.color.map(c => <option key={c} value={c}>{c}</option>)}
              </select>
            </div>
          )}
        </div>
        <div className="mt-4 flex items-center justify-between">
          <div className="text-left">
            {product.offerPrice && <p className="text-xs line-through text-gray-400">{product.price}</p>}
            <p className="font-semibold text-store-500 text-lg">{product.offerPrice || product.price}</p>
          </div>
          <div className="flex items-center gap-3">
            <button onClick={(e)=>{ e.preventDefault(); addToCart(product.id)}} className="text-sm bg-white border rounded-full px-3 py-1 hover:bg-gray-50">Add</button>
            <button onClick={(e)=>{ e.preventDefault(); buyNow(product.id); navigate('/checkout') }} className="text-sm bg-white border border-gray-200 text-gray-800 px-3 py-1 rounded-full hover:bg-gray-50">Buy now</button>
          </div>
        </div>
      </Link>
    </div>
  )
}

export default ProductCard
