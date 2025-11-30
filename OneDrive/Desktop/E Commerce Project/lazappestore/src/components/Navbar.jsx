import React from 'react'
import { Link } from 'react-router-dom'
import { useAppContext } from '../context'
import Logo from './Logo'

const Navbar = () => {
  const { getCartCount, getWishlistCount, user, logout, openCart, isCartOpen, designVariant, setDesignVariant } = useAppContext()
  return (
    <nav className="bg-white border-b shadow-sm">
      <div className="container mx-auto px-6 py-4 flex items-center justify-between">
        <div className="flex items-center gap-4">
          <Logo size="md" flush variant={designVariant} />
          <button
            aria-label="Toggle design"
            title={`Design: ${designVariant}`}
            onClick={() => setDesignVariant(designVariant === 'svg' ? 'text' : 'svg')}
            className="ml-3 px-2 py-1 bg-gray-100 rounded text-sm"
          >
            {designVariant === 'svg' ? 'Old' : 'New'}
          </button>
        </div>
          <div className="hidden md:flex items-center gap-6 text-sm flex-1 justify-center">
            <Link to="/" className="text-gray-600 hover:text-store-500">Home</Link>
            <Link to="/shop" className="text-gray-600 hover:text-store-500">Shop</Link>
            <Link to="/about" className="text-gray-600 hover:text-store-500">About</Link>
            <Link to="/contact" className="text-gray-600 hover:text-store-500">Contact</Link>
          </div>
        <div className="flex items-center gap-3">
          <div className="relative">
            <input className="border border-gray-200 rounded-lg px-3 py-2 w-48 focus:outline-none" placeholder="Search products..." />
            <svg className="w-4 h-4 absolute right-2 top-2 text-muted" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M21 21l-4.35-4.35"></path></svg>
          </div>
          <Link to="/wishlist" className="text-gray-600 hover:text-store-500 flex items-center gap-1"><svg xmlns="http://www.w3.org/2000/svg" className="w-4 h-4" viewBox="0 0 24 24" fill={getWishlistCount() ? 'red' : 'none'} stroke="currentColor"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="1.5" d="M20.84 4.61a5.5 5.5 0 00-7.78 0L12 5.67 9.06 2.61A5.5 5.5 0 101.28 9.39L12 20.23l10.72-10.84a5.5 5.5 0 000-7.78z"></path></svg> Wishlist ({getWishlistCount()})</Link>
          <button onClick={openCart} aria-controls="cart-drawer" aria-expanded={isCartOpen ? 'true' : 'false'} className="text-gray-600 hover:text-store-500 flex items-center gap-1"><svg xmlns="http://www.w3.org/2000/svg" className="w-4 h-4" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="1.5" d="M3 3h2l.4 2M7 13h10l4-8H5.4"></path></svg> Cart ({getCartCount()})</button>
          {user ? (
            <div className="flex items-center gap-2">
              <span className="text-sm text-gray-700">Hi, <strong>{user.name || user.email}</strong></span>
              <button onClick={logout} className="ml-3 px-3 py-2 bg-gray-100 rounded-md text-sm">Logout</button>
            </div>
          ) : (
            <>
              <Link to="/signup" className="ml-3 px-3 py-2 bg-transparent rounded-md text-sm border border-gray-200">Sign up</Link>
              <Link to="/login" className="ml-3 px-3 py-2 bg-gray-100 rounded-md text-sm flex items-center gap-1"><svg xmlns="http://www.w3.org/2000/svg" className="w-4 h-4" viewBox="0 0 24 24" fill="none" stroke="currentColor"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="1.5" d="M16 11a4 4 0 10-8 0"></path></svg> Login</Link>
            </>
          )}
        </div>
      </div>
    </nav>
  )
}

export default Navbar
