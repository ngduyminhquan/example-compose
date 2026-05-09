# Channel Screen SRS

## 1. Purpose

The Channel screen lets users view, search, and filter channel content across video and category views.

## 2. Scope

This document describes the visible UI states, user actions, and system responses for the Channel screen.

Covered states:

- Empty state when no channel content is available.
- Video list state for available videos.
- Search active state when the user enters a keyword.
- Category list state for channel groups.

## 3. Main Flow

- The user opens the Channel screen.
- The system displays the header and search bar.
- If no content is available, the system displays the empty state and the Add Channel button.
- If content is available, the system displays the tab selector and the content for the selected tab.
- The user can switch between All, Recent, and Category tabs.
- The user can enter a search keyword and the system filters the current content immediately.
- The user can tap visible items and actions; unavailable detailed flows respond with toast messages.

## 4. UI Components

- Header bar: left icon, centered title `Channel`, right help icon.
- Search bar: search icon, placeholder `Search`, text input area, clear button when a keyword exists.
- Tab selector: three tabs named `All`, `Recent`, and `Category`, each represented by an icon.
- Empty state: list icon, text `No channels available`, description `Import playlist to discover new channels`, and `Add Channel` button.
- Video card: thumbnail image, video title, favorite icon, and three-dot menu.
- Category item: thumbnail image, category name, and channel count.
- Toast message: short system feedback after actions without a detailed flow.

## 5. Functional Requirements

### 5.1 Empty State

- When no channel content is available, the system displays the empty state.
- The empty state includes the Add Channel button.
- When the user taps Add Channel, the system displays a success toast.
- No additional add-channel flow is shown.

### 5.2 Search

- The search bar is available on the Channel screen.
- When the user enters text, the system filters the current list immediately.
- When the user taps the clear button, the system clears the keyword and restores the unfiltered list for the current tab.
- If no matching result exists, the system displays a no-results state.

### 5.3 Tabs

- The All tab displays all videos.
- The Recent tab displays recent videos.
- The Category tab displays category items.
- When the user selects a tab, the selected tab is visually highlighted.
- The content area updates to match the selected tab.

### 5.4 Video Cards

- Video cards show a thumbnail and title.
- When the user taps a video card, the system displays a toast.
- When the user taps the favorite icon, the system toggles the favorite state and updates the icon state.
- When the user taps the three-dot menu, the system displays a toast indicating options are not available yet.

### 5.5 Category Items

- Category items show a thumbnail, category name, and channel count.
- When the user taps a category item, the system displays a toast.

## 6. User Actions And System Responses

| User action | System response |
| --- | --- |
| Open Channel screen | Display header and search bar. |
| No content exists | Display empty state and Add Channel button. |
| Tap Add Channel | Display success toast. |
| Enter search keyword | Filter the current content immediately. |
| Tap search clear button | Clear keyword and restore current tab content. |
| Select All tab | Display all videos. |
| Select Recent tab | Display recent videos. |
| Select Category tab | Display category list. |
| Tap video card | Display toast. |
| Tap category item | Display toast. |
| Tap favorite icon | Toggle favorite state and update the icon. |
| Tap three-dot menu | Display toast for unavailable options. |
| Search has no match | Display no-results state. |

## 7. Acceptance Criteria

- The Channel screen shows the correct empty state when no content is available.
- The Add Channel button displays a success toast.
- The All, Recent, and Category tabs are visible when content exists.
- Selecting each tab updates the content area accordingly.
- Search filters the currently visible content immediately.
- Clearing search restores the current tab content.
- Video card taps display a toast.
- Category item taps display a toast.
- Favorite icon taps toggle the visible favorite state.
- Three-dot menu taps display a toast.
- No-results state appears when search has no matching content.
