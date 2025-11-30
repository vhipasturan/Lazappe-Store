import React from 'react'
import { Link } from 'react-router-dom'
import logoSrc from '../assets/logo.svg'

// Variant: 'svg' | 'text' — default to 'svg' (original logo image)
export default function Logo({ size = 'md', flush = false, variant = 'svg' }){
  // size: 'sm' | 'md' | 'lg' — controls padding and font-size
  const sizing = {
    sm: { px: flush ? 'px-2' : 'px-3', py: 'py-1', text: 'text-base' },
    md: { px: flush ? 'px-4' : 'px-5', py: 'py-2', text: 'text-2xl' },
    lg: { px: flush ? 'px-6' : 'px-8', py: 'py-3', text: 'text-3xl' }
  }
  const s = sizing[size] || sizing.md

  // Use tailwind classes and a CSS variable to keep the color consistent
  const widthBySize = { sm: 96, md: 128, lg: 180 }
  const heightBySize = { sm: 16, md: 24, lg: 32 }

  if (variant === 'svg') {
    return (
      <Link to="/" className={`inline-flex items-center ${s.px} ${s.py}`} aria-label="Lazappe Store">
        <img src={logoSrc} alt="Lazappe Store" width={widthBySize[size]} height={heightBySize[size]} />
      </Link>
    )
  }

  return (
    <Link
      to="/"
      className={`inline-flex items-center ${s.px} ${s.py} bg-white rounded-lg shadow-sm border-2 border-store-500`} 
      style={{ boxShadow: '0 4px 10px rgba(0,0,0,0.06)' }}
      aria-label="Lazappe Store"
    >
      <span className={`${s.text} font-extrabold tracking-tight leading-none`}> 
        <span className="text-gray-900">Lazappe</span>
        <span className="text-store-500">Store</span>
      </span>
    </Link>
  )
}
